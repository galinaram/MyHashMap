import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MyHashMapTest {
    private MyHashMap<String, Integer> map;

    @Before
    public void setUp() {
        map = new MyHashMap<>();
    }

    @Test
    public void testPutAndGet(){
        map.put("картошка", 10);

        assertEquals(Integer.valueOf(10), map.get("картошка"));
    }

    @Test
    public void testGetNull(){
        assertNull(map.get("морковь"));
    }

    @Test
    public void testRemove(){
        map.put("картошка", 10);
        map.remove("картошка");

        assertNull(map.get("картошка"));
    }

    @Test
    public void testOverwriteValue(){
        map.put("картошка", 10);
        map.put("картошка", 20);

        assertEquals(Integer.valueOf(20), map.get("картошка"));
    }

    @Test
    public void testSize(){
        map.put("картошка", 10);
        map.put("морковь", 20);

        assertEquals(Integer.valueOf(2), Integer.valueOf(map.getSize()));
    }

    @Test
    public void testHashCollisions(){
        map.put("Aa", 1);
        map.put("BB", 2);

        assertEquals(Integer.valueOf(1), map.get("Aa"));
        assertEquals(Integer.valueOf(2), map.get("BB"));
    }
}
