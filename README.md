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
Why is there no setter for species, energy and generation?
A microbe's species never changes after creation, so it is final. Energy and generation track the microbe's internal state and should only update through simulation methods (eat(), live(), and divide()). Leaving out setters stops outside code from faking generations or bringing dead microbes back to life.

Why does tick() save before?
Saving int before = count freezes the number of microbes that existed when the tick started. Because add(daughter) increases count during the loop, using before ensures only existing microbes are processed in the current tick and skips newborn cells.

One bug I met and how I fixed it
In Microbe.eat(int food), checking if (energy + food > 100) caused an integer overflow when passing a huge number like Integer.MAX_VALUE, turning the sum negative and breaking the 100-energy cap. I fixed it by changing the check to if (food >= 100 - energy), which avoids overflow completely.

## 5. Use of AI
- **Gemini**: Used to clarify the specific requirements of the assignment.
- **Claude**: 
  - Explained the core of the assignment and the fundamentals of Java (my prior experience was in C++), providing examples distinct from the code in the assignment itself;
  - Reviewed my `Microbe`, `PetriDish`, and `PetriTests` classes—no errors were found;
  - Generated PlantUML code for the class diagram (`docs/classes.png`) based on my classes;
  - Assisted with Git commands, the `.gitignore` file, and the structure of the `README`, as well as drafting this section.
