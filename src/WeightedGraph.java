import java.util.ArrayList;
import java.util.List;

public class WeightedGraph<V> {

    private boolean directed;

    private List<Vertex<V>> vertices;

    public WeightedGraph(boolean directed) {

        this.directed = directed;

        vertices = new ArrayList<>();
    }

    public void addVertex(Vertex<V> vertex) {

        vertices.add(vertex);
    }

    public void addEdge(Vertex<V> source,
                        Vertex<V> destination,
                        double weight) {

        source.addAdjacentVertex(destination, weight);

        if (!directed) {

            destination.addAdjacentVertex(source, weight);
        }
    }

    public List<Vertex<V>> getVertices() {

        return vertices;
    }
}