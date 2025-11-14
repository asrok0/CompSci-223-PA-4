import java.util.ArrayList;

public class HashingWithProbing {

    public ArrayList<Integer> hashTable;
    public int _size;
    public int _garbage;

    public static final int EMPTY = -1;
    public static final int TOMBSTONE = -9;

    private int hash(int val) {
        return (37 * val + 61) % capacity();
    }   //End hash()

    public HashingWithProbing(int initSize) {
        init(initSize);
    }   //End Constructor

    private void init(int capacity) {

        _size = 0;
        _garbage = 0;
        hashTable = new ArrayList<>();

        for (int i = 0; i < capacity; i++) {hashTable.add(EMPTY);}

    }   //End init()

    private void resize(int newTableSize) {

        ArrayList<Integer> keys = new ArrayList<>();

        for (int val : hashTable) {
            if (val != EMPTY && val != TOMBSTONE) {keys.add(val);}
        }

        init(newTableSize);

        for(int key : keys) {insert(key);}

    }   //End resize()

    public int search(int key) {

        int hashValue = hash(key);

        for (int i = 0; i < capacity(); i++) {
            int current = hashTable.get(hashValue);
            if (current == key) {return hashValue;}
            else if (current == EMPTY) {return -1;}
            hashValue = (hashValue + 1) % capacity();
        }

        return -1;

    }   //End search()

    public int insert(int key) {

        if (_size + _garbage == capacity()) {resize(2*_size);}

        int hashValue = hash(key);

        for (int i = 0; i < capacity(); i++) {

            int current = hashTable.get(hashValue);

            if (current == key) {return -1;}
            else if (current == EMPTY || current == TOMBSTONE) {
                hashTable.set(hashValue, key);
                _size++;
                return hashValue;
            }

            hashValue = (hashValue + 1) % capacity();

        }

        return -1;

    }   //End insert()

    public int remove(int key) {

        int index = search(key);

        if (index < 0) {return -1;}

        hashTable.set(index, TOMBSTONE);
        _size--;
        _garbage++;

        if (_garbage*2 == capacity()) {resize(2*_size);}

        return index;

    }   //End remove()

    public int capacity() {
        return hashTable.size();
    }   //End capacity()

    public int size() {
        return _size;
    }   //End size()

}   //End Class