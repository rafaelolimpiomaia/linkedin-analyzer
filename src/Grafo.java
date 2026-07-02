import java.util.*;

public class Grafo {
    private final Map<String, Map<String, Integer>> adjacencias;

    public Grafo() {
        this.adjacencias = new HashMap<>();
    }

    public void adicionarVertice(String nome) {
        adjacencias.putIfAbsent(nome, new HashMap<>());
    }

    public void adicionarAresta(String origen, String destino, int peso) {
        adicionarVertice(origen);
        adicionarVertice(destino);
        adjacencias.get(origen).put(destino, peso);
        adjacencias.get(destino).put(origen, peso);
    }

    public Set<String> getVertices() {
        return adjacencias.keySet();
    }

    public Map<String, Integer> getVizinhos(String nome) {
        return adjacencias.getOrDefault(nome, Collections.emptyMap());
    }

    public boolean existeVertice(String nome) {
        return adjacencias.containsKey(nome);
    }

    public ResultadoDijkstra dijkstra(String origem, String destino) {
        if (!existeVertice(origem) || !existeVertice(destino)) {
            return new ResultadoDijkstra(Collections.emptyList(), -1);
        }

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> antecessores = new HashMap<>();
        PriorityQueue<NoDijkstra> filaPrioridade = new PriorityQueue<>(Comparator.comparingInt(n -> n.custo));

        for (String vertice : adjacencias.keySet()) {
            distancias.put(vertice, Integer.MAX_VALUE);
        }

        distancias.put(origem, 0);
        filaPrioridade.add(new NoDijkstra(origem, 0));

        while (!filaPrioridade.isEmpty()) {
            NoDijkstra atual = filaPrioridade.poll();
            String u = atual.nome;

            if (u.equals(destino))
                break;

            if (atual.custo > distancias.get(u))
                continue;

            for (Map.Entry<String, Integer> vizinhoEntry : getVizinhos(u).entrySet()) {
                String v = vizinhoEntry.getKey();
                int pesoAresta = vizinhoEntry.getValue();
                int novaDistancia = distancias.get(u) + pesoAresta;

                if (novaDistancia < distancias.get(v)) {
                    distancias.put(v, novaDistancia);
                    antecessores.put(v, u);
                    filaPrioridade.add(new NoDijkstra(v, novaDistancia));
                }
            }
        }

        if (distancias.get(destino) == Integer.MAX_VALUE) {
            return new ResultadoDijkstra(Collections.emptyList(), -1);
        }

        List<String> caminho = new LinkedList<>();
        String passo = destino;

        while (passo != null) {
            caminho.add(0, passo);
            passo = antecessores.get(passo);
        }

        return new ResultadoDijkstra(caminho, distancias.get(destino));
    }

    public static class NoDijkstra {
        String nome;
        int custo;

        public NoDijkstra(String nome, int custo) {
            this.nome = nome;
            this.custo = custo;
        }
    }

    public static class ResultadoDijkstra {
        private final List<String> caminho;
        private final int custoTotal;

        public ResultadoDijkstra(List<String> caminho, int custoTotal) {
            this.caminho = caminho;
            this.custoTotal = custoTotal;
        }

        public List<String> getCaminho() {
            return caminho;
        }

        public int getCustoTotal() {
            return custoTotal;
        }
    }
}