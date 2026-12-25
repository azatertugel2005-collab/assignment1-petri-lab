public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe" + invalid);
        dish.add(invalid);

        dish.add(new Microbe("Azat", "E.coli", 85, 1.0));
        dish.add(new Microbe("Dias", "E.coli", 90, 1.5));
        dish.add(new Microbe("Asyl", "Bacillus", 65, 0.5));
        dish.add(new Microbe("Giant", "Bacillus", 35, 3.0));
        dish.add(new Microbe("Zako", "E.coli", 75, 1.2));

        System.out.println("\n Initial State ");
        dish.printReport();
        PetriDish dish = new PetriDish();
        dish.add(new Microbe("a" , 70));
        dish.add(new Microbe("b" , 30));
        dish.add(new Microbe("c" , 30));
        system.out.println(dish.weakest().get.Name);
        
        for (int t = 1; t <= 9; t++) {
            System.out.println("\n Step " + t + " ===");
            if (t <= 2) {
                dish.feedAll(15);
            }
            int added = dish.tick();
            if (added > 0) {
                System.out.println("New daughters added: " + added);
            }
            dish.printReport();

            if (t == 5 || t == 8) {
                int removed = dish.removeDead();
                if (removed > 0) {
                    System.out.println("Removed dead microbes: " + removed);
                }
            }
        }

        System.out.println("\n Final Summary ");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
