# cljn

Advent of Code in [jank](https://jank-lang.org), a Clojure dialect on LLVM with C++
interop. It needs `jank` and `lein` installed. See the [main README](../README.md) for
inputs and answers.

## Naming

The folder is `cljn`, but the language is jank, so source files end in `.jank`.

| Thing | Name | Example |
| --- | --- | --- |
| Project | `dje-aoc-cljn` | |
| Namespace for a day | `dje-aoc-cljn.y<year>.day<NN>` | `dje-aoc-cljn.y2026.day01` |
| File for a day | `src/dje_aoc_cljn/y<year>/day<NN>.jank` | `src/dje_aoc_cljn/y2026/day01.jank` |
| Solution functions | `part-1`, `part-2` | |
| Test namespace | `<namespace>-test` | `dje-aoc-cljn.resolver-test` |
| Test file | `test/dje_aoc_cljn/<name>_test.jank` | `test/dje_aoc_cljn/resolver_test.jank` |

- **Hyphens and underscores:** a namespace uses `-` where its file path uses `_`, as in
  Clojure. `dje-aoc-cljn` lives in `dje_aoc_cljn/`.
- **The `y` before the year:** symbols can't start with a digit, so `y` keeps each part
  of the namespace a valid name.
- **Day numbers:** always two digits in names (`day01`), but plain numbers on the command
  line (`1`).

The runner finds days by these names; there is no list to update.

## Commands

Run these from `cljn/`:

```bash
tools/new-day 2026 1                     # create the stub for a day
lein run 2026 1                          # run one day
lein run 2026                            # run every day of a year
lein with-profile +release run 2026 1    # run with meaningful timings
lein test                                # check every day's saved answers
```

The top-level `tools/new-day` prepares the inputs and then calls this folder's one.
Neither overwrites existing files.

## Writing a day

`part-1` and `part-2` each take the raw text of the input file, including any trailing
newline, and return the answer. Answers are compared as text, so a number or a string
works. Return `nil` while a part is unsolved.

The puzzle input runs both parts. An example runs only the parts it has an answer for.

| Mark | Meaning |
| --- | --- |
| `✓` | matches the saved answer |
| `✗` | differs from the saved answer |
| `?` | no saved answer to check |
| `-` | not solved: the part returned `nil` |

`lein run` exits with 1 if there is a `✗`. `lein test` also fails when a part with a saved
answer returns `nil`.

## Timing

Each line shows how long that part took. jank compiles a function the first time it's
called, which adds around 20 ms to a normal run. The `release` profile compiles everything
up front, so it starts more slowly but times only the solution.

## jank gotcha: integers wrap at 32 bits

In jank 0.1-alpha, `+`, `-` and `*` silently wrap when both operands fit in 32 bits but
the result doesn't. `(reduce + ...)` hits this too:

```clojure
(+ 2000000000 2000000000)   ; => -294967296
(+' 2000000000 2000000000)  ; => 4000000000
```

Use `+'`, `-'` and `*'`, or start from a big integer literal such as `0N`, when a result
might pass about 2.1 billion.

## Files

| File | Purpose |
| --- | --- |
| `src/dje_aoc_cljn/resolver.jank` | finds namespaces, source files, inputs and answers |
| `src/dje_aoc_cljn/main.jank` | the runner |
| `test/dje_aoc_cljn/answers_test.jank` | checks every day against its saved answers |
| `test/dje_aoc_cljn/resolver_test.jank` | tests for the resolver |
| `tools/new-day` | creates a day's stub |
