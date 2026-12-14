# Advent of Code

My [Advent of Code](https://adventofcode.com) solutions, in many languages. Each
language has its own top-level folder, and they all share one set of inputs.

## Inputs

Advent of Code asks that puzzle inputs stay out of public repos, so inputs, examples
and answers live in a separate private repo. `inputs` is a git-ignored symlink to it:

```bash
tools/link-inputs                          # links to ../dje-aoc-inputs
AOC_INPUTS=/path/to/inputs tools/link-inputs   # links to somewhere else
```

Files in the inputs repo:

| File | Contents |
| --- | --- |
| `<year>/dayNN.input.txt` | puzzle input |
| `<year>/dayNN.answers.txt` | answers for the puzzle input |
| `<year>/dayNN_example-1.input.txt` | example from the puzzle text (`_example-2` for a second, and so on) |
| `<year>/dayNN_example-1.answers.txt` | answers for that example |

Every `<name>.input.txt` has its answers in `<name>.answers.txt`: part 1 on line 1, part 2
on line 2. A blank or missing line means there is no answer to check for that part.

## Session cookie

`tools/fetch-input` reads the session cookie from `~/.config/aoc/session`, outside both
repos. To set it up:

1. Log in at [adventofcode.com](https://adventofcode.com).
2. Open the browser's developer tools and find the cookies for `https://adventofcode.com`
   (Application tab in Chrome, Storage tab in Firefox and Safari).
3. Copy the value of the `session` cookie and save it, without the `session=` prefix:

```bash
mkdir -p ~/.config/aoc
pbpaste > ~/.config/aoc/session
chmod 600 ~/.config/aoc/session
```

If fetching starts failing, the cookie may have expired; log in and copy it again.

## Day to day

1. `tools/new-day 2026 1` fetches the input and creates empty example and answers files.
2. Paste the example from the puzzle into `inputs/2026/day01_example-1.input.txt`, and its
   answers into `inputs/2026/day01_example-1.answers.txt`.
   If there are more examples, `tools/new-example 2026 1` adds the next pair of empty files;
   `tools/new-example 2026 1 3` adds three.
3. Solve it.
4. Fill in `inputs/2026/day01.answers.txt`.
5. Commit in both repos: the solution here, the input files in the inputs repo.

## Progress

Stars earned out of those available that year, such as `6/24`. Add a row when starting a
year, and a column when starting a language; `–` means not started.

The last day's second star has no puzzle, so count it once the rest of the year is done
in that language.

| Year | cljn |
| --- | --- |
| 2026 | 4/24 |
