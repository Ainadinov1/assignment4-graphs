public abstract class Search<V> {

    protected Vertex<V> source;

    public Search(Vertex<V> source) {

        this.source = source;
    }

    public abstract void search();
}