import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Getter
@Setter
public class MyHashMap<K,V> implements MyMap<K,V>{
    private Node<K,V>[] table;
    int size;
    int capacity;
    double loadFactor;

    @NoArgsConstructor
    @Getter
    @Setter
    private static class Node<K,V> {
        int hash;
        K key;
        V value;
        Node<K,V> next;

        Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    public MyHashMap(){
        this.capacity = 16;
        this.table = new Node[capacity];
        this.loadFactor = 0.75;
        log.info("HashMap created with capacity: {}, load factor: {}", capacity, loadFactor);
    }

    @Override
    public void put(K key, V value){
        int index = getIndex(key);
        log.debug("PUT key: {}, value: {}", key, value);

        Node<K,V> current = table[index];
        if (size >= capacity * loadFactor){
            log.warn("Resizing map from {} to {}", capacity, (int) capacity*1.5);
            resize();
        }
        if (current == null){
            table[index] = new Node<>(key, value);
            size++;
        } else {
            Node<K,V> prev = null;
            while (current != null){
                if (current.key.equals(key)){
                    current.value = value;
                    return;
                }
                prev = current;
                current = current.next;
            }
            prev.next = new Node<>(key, value);
            size++;
        }
    }

    @Override
    public V get(K key){
        int index = getIndex(key);
        log.debug("GET called for key: {}", key);

        Node<K,V> current = table[index];
        while (current != null){
            if (current.key.equals(key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public void remove(K key){
        log.debug("REMOVE key: {}", key);
        int index = getIndex(key);
        Node<K,V> current = table[index];
        Node<K,V> prev = null;

        while (current != null){
            if (current.key.equals(key)){
                if (prev == null){
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }

    }

    private int getIndex(K key){
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % capacity;
    }
    private void resize(){
        log.debug("Starting resize operation");
        int newCapacity = (int) (capacity * 1.5);
        Node<K,V>[] newTable = new Node[newCapacity];

        for (int i = 0; i < capacity; i++) {
            Node<K,V> current = table[i];
            while (current != null){
                Node<K,V> next = current.next;
                int newIndex = Math.abs(current.key.hashCode())%newCapacity;
                current.next = newTable[newIndex];
                newTable[newIndex] = current;
                current = next;
            }

        }
        this.table = newTable;
        this.capacity = newCapacity;
    }
}
