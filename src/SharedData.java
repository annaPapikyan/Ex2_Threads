import java.util.ArrayList;

/**
 * Stores the input values, target, and shared search results used by the
 * worker threads.
 *
 * <p>The input values are stored in an {@code ArrayList<Integer>}. The
 * {@code winArray} boolean array has one entry for each input value.</p>
 */
public class SharedData {
    private ArrayList<Integer> array;
    private boolean[] winArray;
    private boolean flag;
    private final int b;

    /**
     * Creates shared search data for the supplied values and target.
     *
     * @param array the values to search, stored in an {@code ArrayList<Integer>}
     * @param b the target value for the search
     */
    public SharedData(ArrayList<Integer> array, int b) {
        this.array = array;
        this.winArray = new boolean[array.size()];
        this.b = b;
    }

    /**
     * Returns the boolean markers associated with the input values.
     *
     * @return the result marker array, with one entry per input value
     */
    public boolean[] getWinArray() {
        return winArray;
    }

    /**
     * Replaces the boolean markers associated with the input values.
     *
     * @param winArray the result marker array to store
     */
    public void setWinArray(boolean[] winArray) {
        this.winArray = winArray;
    }

    /**
     * Returns the input values to be searched.
     *
     * @return the values stored in an {@code ArrayList<Integer>}
     */
    public ArrayList<Integer> getArray() {
        return array;
    }

    /**
     * Returns the target value for the search.
     *
     * @return the target value
     */
    public int getB() {
        return b;
    }

    /**
     * Reports whether a matching result has been found.
     *
     * @return {@code true} if a matching result has been found;
     *         {@code false} otherwise
     */
    public boolean getFlag() {
        return flag;
    }

    /**
     * Updates whether a matching result has been found.
     *
     * @param flag {@code true} if a matching result has been found;
     *             {@code false} otherwise
     */
    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}
