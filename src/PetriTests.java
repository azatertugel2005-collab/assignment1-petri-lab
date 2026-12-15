public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // --- Normal cases (обычные случаи) ---
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 1.5);
        check("normal: constructor sets fields",
                m1.getName().equals("Alpha") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        m1.eat(25);
        check("normal: eat increases energy and allows divide",
                m1.getEnergy() == 85 && m1.canDivide());

        Microbe daughter = m1.divide();
        check("normal: divide splits energy and creates gen 2 daughter",
                daughter != null && m1.getEnergy() == 42
                        && daughter.getName().equals("Alpha-g2")
                        && daughter.getEnergy() == 42 && daughter.getGeneration() == 2);

        PetriDish dish = new PetriDish("LabDish", 5);
        dish.add(m1);
        dish.add(daughter);
        check("normal: dish tracks count and averageEnergy",
                dish.getCount() == 2 && Math.abs(dish.averageEnergy() - 42.0) < 0.001);

        // --- Boundary cases (граничные случаи) ---
        Microbe zeroEnergy = new Microbe("Zero", "Bacillus", 0, 0.5);
        check("boundary: energy 0 is valid and alive before live()",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.isAlive() && zeroEnergy.getSize() == 0.5);

        zeroEnergy.live();
        check("boundary: live() kills microbe when energy drops to 0",
                zeroEnergy.getEnergy() == 0 && !zeroEnergy.isAlive());

        Microbe maxCap = new Microbe("Full", "E.coli", 80, 10.0);
        maxCap.eat(Integer.MAX_VALUE);
        check("boundary: energy caps at 100 without int overflow",
                maxCap.getEnergy() == 100 && maxCap.canDivide());

        Microbe belowDivide = new Microbe("Almost", "E.coli", 79, 1.0);
        check("boundary: energy 79 cannot divide",
                !belowDivide.canDivide() && belowDivide.divide() == null);

        // --- Invalid cases (невалидные случаи) ---
        Microbe invalid = new Microbe("   ", null, -10, Double.NaN);
        check("invalid: defaults applied for blank name, null species, negative energy, NaN size",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("invalid: setName and setSize reject bad values without changing state",
                !invalid.setName("") && !invalid.setSize(10.5)
                        && !invalid.setSize(Double.NaN)
                        && invalid.getName().equals("microbe") && invalid.getSize() == 1.0);

        check("invalid: dead microbe cannot eat",
                !zeroEnergy.eat(50) && zeroEnergy.getEnergy() == 0);

        PetriDish invalidDish = new PetriDish("", 0);
        check("invalid: dish defaults label and capacity, rejects null add",
                invalidDish.getLabel().equals("dish") && invalidDish.getCapacity() == 10
                        && !invalidDish.add(null) && invalidDish.get(0) == null);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}