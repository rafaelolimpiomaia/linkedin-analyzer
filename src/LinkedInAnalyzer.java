import java.util.*;

public class LinkedInAnalyzer {
    private final Grafo rede;

    public LinkedInAnalyzer(Grafo rede) {
        this.rede = rede;
    }

    public static class Sugestao {
        private final String nome;
        private final int amigosEmComum;

        public Sugestao(String nome, int amigosEmComum) {
            this.nome = nome;
            this.amigosEmComum = amigosEmComum;
        }

        public String getNome() {
            return nome;
        }

        public int getAmigosEmComum() {
            return amigosEmComum;
        }
    }

    public List<Sugestao> sugerirConexoes(String usuario) {
        if (!rede.existeVertice(usuario)) {
            return Collections.emptyList();
        }

        Map<String, Integer> contagemAmigosComum = new HashMap<>();
        Set<String> contatosDiretos = rede.getVizinhos(usuario).keySet();

        for (String amigo : contatosDiretos) {
            for (String amigoDoAmigo : rede.getVizinhos(amigo).keySet()) {
                if (!amigoDoAmigo.equals(usuario) && !contatosDiretos.contains(amigoDoAmigo)) {
                    contagemAmigosComum.put(
                        amigoDoAmigo,
                        contagemAmigosComum.getOrDefault(amigoDoAmigo, 0) + 1
                    );
                }
            }
        }

        List<Sugestao> sugestoes = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : contagemAmigosComum.entrySet()) {
            sugestoes.add(new Sugestao(entry.getKey(), entry.getValue()));
        }

        sugestoes.sort((s1, s2) ->
                Integer.compare(s2.getAmigosEmComum(), s1.getAmigosEmComum()));

        return sugestoes;
    }

    public int calcularGrauSeparacao(String origem, String destino) {
        if (!rede.existeVertice(origem) || !rede.existeVertice(destino))
            return -1;

        if (origem.equals(destino))
            return 0;

        Queue<String> fila = new LinkedList<>();
        Map<String, Integer> passos = new HashMap<>();

        fila.add(origem);
        passos.put(origem, 0);

        while (!fila.isEmpty()) {
            String atual = fila.poll();
            int passosAtuais = passos.get(atual);

            if (atual.equals(destino)) {
                return passosAtuais;
            }

            for (String vizinho : rede.getVizinhos(atual).keySet()) {
                if (!passos.containsKey(vizinho)) {
                    passos.put(vizinho, passosAtuais + 1);
                    fila.add(vizinho);
                }
            }
        }

        return -1;
    }

    public Grafo.ResultadoDijkstra obterRotaMaiorAfinidade(String origem, String destino) {
        return rede.dijkstra(origem, destino);
    }

    public List<List<String>> mapearSubRedes() {
        List<List<String>> subRedes = new ArrayList<>();
        Set<String> visitados = new HashSet<>();

        for (String vertice : rede.getVertices()) {
            if (!visitados.contains(vertice)) {
                List<String> subRedeAtual = new ArrayList<>();
                Queue<String> fila = new LinkedList<>();

                fila.add(vertice);
                visitados.add(vertice);

                while (!fila.isEmpty()) {
                    String atual = fila.poll();
                    subRedeAtual.add(atual);

                    for (String vizinho : rede.getVizinhos(atual).keySet()) {
                        if (!visitados.contains(vizinho)) {
                            visitados.add(vizinho);
                            fila.add(vizinho);
                        }
                    }
                }

                Collections.sort(subRedeAtual);
                subRedes.add(subRedeAtual);
            }
        }

        return subRedes;
    }
}