import java.util.ArrayList;

/**
 * Searches the shared input values for a combination that matches the target.
 *
 * <p>The input values are stored in an {@code ArrayList<Integer>}, while
 * {@code winArray} remains a boolean array with one marker per input value.
 * The worker uses its thread name to choose which top-level search branch
 * to evaluate.</p>
 */
public class ThreadCheckArray implements Runnable {
    /** Indicates whether this worker has found a matching combination. */
    private boolean flag;

    /** Marks input positions included in a matching combination. */
    private boolean[] winArray;

    /** Shared input values, target, and result state. */
    SharedData sd;

    /** Input values to search. */
    ArrayList<Integer> array;

    /** Target value for the search. */
    int b;

    /**
     * Creates a worker using the input values and target in the shared data.
     *
     * @param sd shared values, target, and result state
     */
    public ThreadCheckArray(SharedData sd) {
        this.sd = sd;
        synchronized (sd) {
            array = sd.getArray();
            b = sd.getB();
        }
        winArray = new boolean[array.size()];
    }

    /**
     * Recursively searches the first {@code n} values for a combination
     * matching the remaining target.
     *
     * @param n the number of values remaining in this search branch
     * @param b the remaining target value to match
     */
    void rec(int n, int b) {
        synchronized (sd) {
            if (sd.getFlag()) return;
        }
        if (n == 1) {
            if(b == 0 || b == array.get(n-1)) {
                flag = true;
                synchronized (sd) { sd.setFlag(true); }
            }
            if (b == array.get(n-1)) winArray[n-1] = true;
            return;
        }

        rec(n-1, b - array.get(n-1));
        if (flag) winArray[n-1] = true;
        synchronized (sd) {
            if (sd.getFlag()) return;
        }
        rec(n-1, b);
    }

    /**
     * Runs this worker's search branch and publishes its markers if it finds
     * a matching combination.
     */
    @Override
    public void run() {
        if (array.size() != 1)
            if (Thread.currentThread().getName().equals("thread1"))
                rec(array.size()-1, b - array.get(array.size() - 1));
            else
                rec(array.size()-1, b);
        if (array.size() == 1)
            if (b == array.get(0) && !flag) {
                winArray[0] = true;
                flag = true;
                synchronized (sd) { sd.setFlag(true); }
            }
        if (flag) {
            if (Thread.currentThread().getName().equals("thread1"))
                winArray[array.size() - 1] = true;
            synchronized (sd) { sd.setWinArray(winArray); }
        }
    }
}
