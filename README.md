# Petri Lab: Grow Your First Colony

## 1. What the program does
Petri Lab is a console-based Java simulation of a bacterial colony living inside a Petri dish. The `Microbe` class models individual organisms with encapsulated state, input validation, energy consumption, feeding, and binary division. The `PetriDish` class stores microbes in a fixed-capacity array, advances time step by step in discrete ticks, and tracks colony statistics. Both classes enforce strict invariants so invalid inputs never crash the program or corrupt object state.

## 2. How to compile and run
Java 17 or newer.
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
## 3. Screenshots
### Main
![Main](docs/screenshots/main.png)
### Tests
![Tests](docs/screenshots/tests.png)

## 4. Questions
**Why is there no setter for species, energy and generation?**
A microbe's `species` is a permanent biological trait fixed at creation (`final`), so external code should not be able to change it. `energy` and `generation` represent internal lifecycle state that must only change through controlled simulation rules (`eat()`, `live()`, and `divide()`). Omitting setters for them prevents outside code from reviving dead microbes, bypassing energy bounds, or faking generation numbers.

**Why does tick() save before?**
Saving `int before = count` captures the exact number of microbes present at the start of the tick. Inside the division loop, `add(daughter)` increments `count` as newborn microbes are placed into the array, so iterating up to `count` would process newly added cells in the same tick. Even though a daughter (`energy <= 50`) cannot divide immediately, saving `before` avoids redundant `divide()` calls on newborns and ensures only pre-existing microbes act during the current tick.

**One bug I met and how I fixed it**
In `Microbe.eat(int food)`, checking `if (energy + food > 100)` caused an integer overflow when a huge value like `Integer.MAX_VALUE` was passed, wrapping the sum to a negative number and failing to cap energy at 100. I fixed this by rewriting the check as `if (food >= 100 - energy)`, which avoids addition overflow completely.

## 5. AI use
## 5. Use of AI
- **Gemini**: Used to clarify the specific requirements of the assignment.
- **Claude**: 
  - Explained the core of the assignment and the fundamentals of Java (my prior experience was in C++), providing examples distinct from the code in the assignment itself;
  - Reviewed my `Microbe`, `PetriDish`, and `PetriTests` classes—no errors were found;
  - Generated PlantUML code for the class diagram (`docs/classes.png`) based on my classes;
  - Assisted with Git commands, the `.gitignore` file, and the structure of the `README`, as well as drafting this section.