public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph =
                new WeightedGraph<>(false);

        Vertex<String> a =
                new Vertex<>("A");

        Vertex<String> b =
                new Vertex<>("B");

        Vertex<String> c =
                new Vertex<>("C");

        Vertex<String> d =
                new Vertex<>("D");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);

        graph.addEdge(a, b, 5);

        graph.addEdge(a, c, 2);

        graph.addEdge(b, d, 1);

        graph.addEdge(c, d, 7);

        System.out.println("BFS:");

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(a);

        bfs.search();

        System.out.println("\nDijkstra:");

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(a);

        dijkstra.search();
    }
}