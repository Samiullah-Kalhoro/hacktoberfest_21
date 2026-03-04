# hacktoberfest_21

A beginner-friendly collection of algorithms, data-structure implementations, and small learning projects in multiple languages (C/C++, Java, Python, JavaScript, and more). Originally created for **Hacktoberfest 2021**, but contributions are welcome anytime.

## What you’ll find here

- Single-file algorithm/DS examples (mostly in the repo root)
- Small projects grouped into folders (e.g. games, utilities, demos)

This repo is intentionally a “grab-bag” — there isn’t one unified build system.

## Quick start (run a file)

Pick any file and run it with the appropriate toolchain.

### Python

```bash
python3 path/to/script.py
```

### C

```bash
gcc path/to/program.c -o app && ./app
```

### C++

```bash
g++ -std=c++17 -O2 path/to/program.cpp -o app && ./app
```

### Java

```bash
javac path/to/File.java && java File
```

> Note: Some Java files may use packages; in that case, compile/run from the correct directory and use the fully-qualified class name.

### JavaScript

```bash
node path/to/script.js
```

## Contributing

### Typical workflow

1. Fork this repository
2. Clone your fork
3. Create a new branch
4. Make your change
5. Verify it runs/compiles
6. Commit + push
7. Open a Pull Request

```bash
git clone https://github.com/<your-username>/hacktoberfest_21.git
cd hacktoberfest_21
git checkout -b my-contribution

# edit files...

git status
git add <files>
git commit -m "Describe your change"
git push -u origin my-contribution
```

### Contribution guidelines

- Keep PRs focused (one algorithm / fix / improvement per PR is ideal)
- Prefer clear, descriptive file names
- Don’t submit duplicated solutions already present in the repo
- Only contribute code you have the right to submit (avoid copying from sources with restrictive licenses)
- If your code needs input/output, add a short note in the file or in the PR description on how to run it

## Code of Conduct

By participating, you agree to follow the [Code of Conduct](code%20of%20conduct.md).

## License

There is currently no `LICENSE` file in this repository. If you want to add one, please open an issue or PR so maintainers can confirm the intended licensing.

