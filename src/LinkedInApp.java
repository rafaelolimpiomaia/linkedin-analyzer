import java.util.List;

public class LinkedInApp {

    public static void main(String[] args) {

        Grafo redeSocial = new Grafo();

        redeSocial.adicionarVertice("Ana");
        redeSocial.adicionarVertice("Bruno");
        redeSocial.adicionarVertice("Carlos");
        redeSocial.adicionarVertice("Daniela");
        redeSocial.adicionarVertice("Eduardo");
        redeSocial.adicionarVertice("Fernanda");
        redeSocial.adicionarVertice("Gabriel");
        redeSocial.adicionarVertice("Hugo");
        redeSocial.adicionarVertice("Igor");
        redeSocial.adicionarVertice("Juliana");

        redeSocial.adicionarAresta("Ana", "Bruno", 1);
        redeSocial.adicionarAresta("Ana", "Carlos", 2);
        redeSocial.adicionarAresta("Ana", "Daniela", 8);
        redeSocial.adicionarAresta("Bruno", "Eduardo", 1);
        redeSocial.adicionarAresta("Carlos", "Eduardo", 1);
        redeSocial.adicionarAresta("Daniela", "Fernanda", 5);
        redeSocial.adicionarAresta("Eduardo", "Fernanda", 1);
        redeSocial.adicionarAresta("Gabriel", "Hugo", 1);
        redeSocial.adicionarAresta("Igor", "Juliana", 1);

        LinkedInAnalyzer analyzer = new LinkedInAnalyzer(redeSocial);

        System.out.println("====================================================");
        System.out.println("🚀 Executando Testes do LinkedIn Analyzer");
        System.out.println("====================================================\n");

        System.out.println("--- 👥 Missão 2: Sugestões de Conexões para Ana ---");

        List<LinkedInAnalyzer.Sugestao> sugestoesAna = analyzer.sugerirConexoes("Ana");

        for (LinkedInAnalyzer.Sugestao s : sugestoesAna) {
            System.out.println("Sugestão: " + s.getNome()
                    + " | Amigos em Comum: "
                    + s.getAmigosEmComum());
        }

        System.out.println();

        System.out.println("--- 📏 Missão 3: Graus de Separação (Mínimo de Passos) ---");
        System.out.println("De Ana para Fernanda: "
                + analyzer.calcularGrauSeparacao("Ana", "Fernanda")
                + " passo(s)");

        System.out.println("De Ana para Gabriel (Isolado): "
                + analyzer.calcularGrauSeparacao("Ana", "Gabriel")
                + " passo(s)");

        System.out.println();

        System.out.println("--- 🎯 Missão 4: Rota de Maior Afinidade (Menor Peso Acumulado) ---");

        System.out.println("Caso de Teste Clássico: Ana -> Fernanda");

        Grafo.ResultadoDijkstra resultado =
                analyzer.obterRotaMaiorAfinidade("Ana", "Fernanda");

        System.out.println("Melhor Rota Encontrada: "
                + resultado.getCaminho());

        System.out.println("Custo Total de Afinidade: "
                + resultado.getCustoTotal());

        System.out.println("\nTentativa com perfis inalcançáveis: Ana -> Igor");

        Grafo.ResultadoDijkstra resultadoIsolado =
                analyzer.obterRotaMaiorAfinidade("Ana", "Igor");

        System.out.println("Melhor Rota Encontrada: "
                + resultadoIsolado.getCaminho());

        System.out.println("Custo Total de Afinidade: "
                + resultadoIsolado.getCustoTotal());

        System.out.println();

        System.out.println("--- 🗺️ Missão 5: Mapeamento de Sub-redes Isoladas ---");

        List<List<String>> subRedes = analyzer.mapearSubRedes();

        for (int i = 0; i < subRedes.size(); i++) {
            System.out.println("Sub-rede #" + (i + 1) + ": " + subRedes.get(i));
        }

        System.out.println("\n====================================================");
    }
}
