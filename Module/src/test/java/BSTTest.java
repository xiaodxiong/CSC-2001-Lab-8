import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BSTTest {

    static BST<Integer> empty() {
        return new BST<>(null, 0);
    }

    static BST<Integer> test(int[] vals) {
        BST<Integer> t = empty();
        for (int i = 0; i < vals.length; i++) {
            t = t.insert(vals[i]);
        }
        return t;
    }

    // ---- insert ----
    @Test
    void insertEmpty() {
        BST<Integer> t = empty().insert(5);
        assertEquals(5, t.root().value());
        assertEquals(1, t.size());
    }

    @Test
    void insert() {
        BST<Integer> t = test(new int[]{5, 3, 8});
        assertEquals(3, t.root().left().value());
        assertEquals(8, t.root().right().value());
        assertEquals(3, t.size());
    }

    @Test
    void insertDuplicate() {
        BST<Integer> t = test(new int[]{5, 3}).insert(3);
        assertEquals(3, t.size());
    }

    @Test
    void searchEmptyTree() {
        assertFalse(empty().search(5));
    }

    @Test
    void search() {
        BST<Integer> t = test(new int[] {5, 3, 8, 9});
        assertTrue(t.search(5));
        assertTrue(t.search(3));
        assertTrue(t.search(9));
    }

    @Test
    void searchFail() {
        assertFalse(test(new int[]{5, 3, 8}).search(4));
    }

    @Test
    void searchLongitude() {
        BST<Spot> t = new BST<Spot>(null, 0).insert(new Spot("abcd", 10, 50));
        assertTrue(t.search(new Spot("wxyz", 10, 10)));
    }

    @Test
    void deleteEmpty() {
        BST<Integer> t = empty().delete(5);
        assertNull(t.root());
    }

    @Test
    void delete1() {
        BST<Integer> t = test(new int[]{5, 3, 8}).delete(3);
        assertFalse(t.search(3));
        assertTrue(t.search(5));
        assertTrue(t.search(8));
        assertEquals(2, t.size());
    }

    @Test
    void delete2() {
        BST<Integer> t = test(new int[]{5, 3, 1}).delete(3);
        assertFalse(t.search(3));
        assertEquals(1, t.root().left().value());
    }

    @Test
    void delete3() {
        BST<Integer> t = test(new int[]{5, 3, 8}).delete(5);
        assertEquals(8, t.root().value());
        assertEquals(3, t.root().left().value());
        assertFalse(t.search(5));
        assertEquals(2, t.size());
    }

    @Test
    void deleteFail() {
        BST<Integer> t = test(new int[]{5, 3}).delete(99);
        assertEquals(2, t.size());
        assertTrue(t.search(5));
        assertTrue(t.search(3));
    }

    @Test
    void greatestLowerBoundEmpty() {
        assertNull(empty().greatestLowerBound(5));
    }

    @Test
    void greatestLowerBound1() {
        assertEquals(5, test(new int[]{1, 5, 9}).greatestLowerBound(5));
    }

    @Test
    void greatestLowerBound2() {
        assertEquals(5, test(new int[]{1, 5, 9}).greatestLowerBound(7));
    }

    @Test
    void greatestLowerBound3() {
        assertEquals(9, test(new int[]{1, 5, 9}).greatestLowerBound(100));
    }
}