import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V>
        extends Search<V> {

    public DijkstraSearch(Vertex<V> source) {

        super(source);
    }

    @Override
    public void search() {

        Map<Vertex<V>, Double> distances =
                new HashMap<>();

        PriorityQueue<Vertex<V>> pq =
                new PriorityQueue<>(
                        Comparator.comparingDouble(
                                distances::get
                        )
                );

        distances.put(source, 0.0);

        pq.add(source);

        while (!pq.isEmpty()) {

            Vertex<V> current =
                    pq.poll();

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor =
                        entry.getKey();

                double weight =
                        entry.getValue();

                double newDistance =
                        distances.get(current)
                                + weight;

                if (!distances.containsKey(neighbor)
                        || newDistance <
                        distances.get(neighbor)) {

                    distances.put(neighbor,
                            newDistance);

                    pq.add(neighbor);
                }
            }
        }

        for (Map.Entry<Vertex<V>, Double> entry :
                distances.entrySet()) {

            System.out.println(
                    source + " -> "
                            + entry.getKey()
                            + " = "
                            + entry.getValue()
            );
        }
    }
}