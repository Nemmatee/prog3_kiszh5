public class ConcurrentMorph<K, V> implements Morph<K, V> {

    private final Morph<K, V> wrapped;

    public ConcurrentMorph(Morph<K, V> wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public synchronized void put(K k, V v) {
        wrapped.put(k, v);
    }

    @Override
    public synchronized V get(K k) {
        return wrapped.get(k);
    }
}
