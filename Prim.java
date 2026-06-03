import java.util.Arrays;

public class Prim {

    private static final int INFINITO = Integer.MAX_VALUE;

    private static final int V = 5;

    private static int encontrarMenorChave(int[] chave, boolean[] naMst) {

        int min = INFINITO;
        int indiceMin = -1;

        for (int v = 0; v < V; v++) {
            if (!naMst[v] && chave[v] < min) {
                min = chave[v];
                indiceMin = v;
            }
        }

        return indiceMin;
    }

    private static void imprimirMST(int[] pai, int[][] grafo) {
        System.out.println("Aresta \tPeso");
        for (int i = 1; i < V; i++) {
            System.out.println(pai[i] + " - " + i + " \t" + grafo[i][pai[i]]);
        }
    }

    public static void prim(int[][] grafo) {

        int[] pai = new int[V];

        int[] chave = new int[V];

        boolean[] naMst = new boolean[V];

        Arrays.fill(chave, INFINITO);
        Arrays.fill(naMst, false);

        chave[0] = 0;

        pai[0] = -1;

        for (int contador = 0; contador < V - 1; contador++) {

            int u = encontrarMenorChave(chave, naMst);

            naMst[u] = true;

            for (int v = 0; v < V; v++) {
                if (grafo[u][v] != 0 && !naMst[v] && grafo[u][v] < chave[v]) {

                    pai[v] = u;

                    chave[v] = grafo[u][v];
                }
            }
        }

        imprimirMST(pai, grafo);
    }

    public static void main(String[] args) {

        int[][] grafo = {
            { 0, 2, 0, 6, 0 },
            { 2, 0, 3, 8, 5 },
            { 0, 3, 0, 0, 7 },
            { 6, 8, 0, 0, 9 },
            { 0, 5, 7, 9, 0 }
        };

        System.out.println("Arvore Geradora Minima (MST) gerada pelo algoritmo de Prim:");
        prim(grafo);

    }
}
