# Threaded Subset Sum

A Java academic exercise that searches for a subset of integer values whose
sum equals a user-supplied target. The search is split between two Java
threads, and a boolean marker array represents a discovered subset.

## How the algorithm works

For input values \(A = [a_0, a_1, \ldots, a_{n-1}]\) and target \(b\), the
Subset Sum question is whether some subset of the input values adds up to
\(b\). Each input position can be either included or excluded, so the
straightforward recursive search explores those two choices:

- **Include** the current value and subtract it from the remaining target.
- **Exclude** the current value and leave the remaining target unchanged.

`ThreadCheckArray.rec(n, remaining)` performs this include/exclude recursion
over the values before index `n`. The two top-level branches divide the work:
the worker named `thread1` starts with the final value included, while the
other worker starts with it excluded. A successful search sets positions in
`winArray`, where `true` indicates a selected input position. The console
program prints the values and markers after both workers finish.

The recursive approach can examine exponentially many subsets in the worst
case (approximately \(O(2^n)\) time) and has recursion depth proportional to
the number of input values. This implementation is intended as a teaching
example rather than an optimized solver.

## Threads and synchronization

Both workers refer to the same `SharedData` instance. Its `flag` records
whether a solution has been found. The workers synchronize on that shared
object when checking or updating the flag, so the check-and-publish accesses
are coordinated and the other worker can stop exploring after a solution is
reported. A worker also publishes its marker array while holding the same
monitor.

The main program starts both threads and calls `join()` on each one before it
reads and prints the search result. Joining ensures the worker threads have
finished before the output is produced.

## Data structure

The search input has been refactored from an integer array to
`ArrayList<Integer>` in `SharedData` and `ThreadCheckArray`. The collection's
`size()` supplies its length, and `get(index)` retrieves values. The result
markers remain `boolean[]`; they are sized to match the collection with
`new boolean[array.size()]`.

**Migration status:** `TestThreadCheckArray` still uses `int[]` and accesses
the input through `.length`. It has not yet been migrated to the
`ArrayList<Integer>` constructor and API, so the project currently needs that
caller updated before the complete application will compile and run with the
refactored classes.

## Source layout

| File | Purpose |
| --- | --- |
| `src/SharedData.java` | Holds the input values, target, result markers, and shared found flag. |
| `src/ThreadCheckArray.java` | Implements a recursive search worker. |
| `src/TestThreadCheckArray.java` | Reads input, starts the two workers, and prints results; its array API still needs migration. |

## Javadoc

The main data and worker classes and their methods are documented with
Javadoc. Generic type references in documentation use inline code formatting,
for example `{@code ArrayList<Integer>}`, so angle brackets are not parsed as
Javadoc tags. Once the input driver has been migrated, documentation can be
generated from the source with:

```text
javadoc -d docs src\*.java
```

## Authors and Git collaboration

The available Git history identifies **annaPapikyan** as the author of the
initial project commit and the subsequent `ArrayList<Integer>` refactor with
Javadoc. The history available in this repository does not identify additional
authors, reviewers, or separate collaboration roles, so no further roles are
attributed here. Git commit authorship is recorded in the repository history.

## License

This project is designated for the **Braude College Academic License**.
The license's official terms are not included in this repository; consult the
college-provided license text for the applicable permissions and conditions
before copying, modifying, or distributing the project.
