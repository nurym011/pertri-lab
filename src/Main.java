
public class Main {

    public static void main(String[] args) {

        // Create Petri dish
        PetriDish dish = new PetriDish("Dish A", 20);

        // Create microbes
        Microbe student = new Microbe("NURYM", "E.coli", 70, 1.0);

        Microbe tiny = new Microbe("Tiny", "Bacillus", 100, 0.5);

        Microbe giant = new Microbe("Giant", "E.coli", 20, 10.0);

        Microbe milo = new Microbe("Milo", "Bacillus", 60, 1.5);

        Microbe nova = new Microbe("Nova", "E.coli", 45, 2.0);

        // Create microbe with invalid values
        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input:");
        System.out.println(invalid);

        // Add five normal microbes
        dish.add(student);
        dish.add(tiny);
        dish.add(giant);
        dish.add(milo);
        dish.add(nova);

        System.out.println("\nINITIAL REPORT");
        dish.printReport();

        // Run simulation for 8 ticks
        for (int i = 1; i <= 8; i++) {

            System.out.println("\n========== TICK " + i + " ==========");

            // Feed microbes at selected ticks
            if (i == 3 || i == 6) {
                System.out.println("Feeding all microbes...");
                dish.feedAll(40);
            }

            // Move time forward
            int daughters = dish.tick();

            System.out.println("Daughters added: " + daughters);

            // Print report after each tick
            dish.printReport();

            // Remove dead microbes
            int removed = dish.removeDead();

            System.out.println("Dead microbes removed: " + removed);
        }

        // Final results
        System.out.println("\n========== FINAL RESULTS ==========");

        System.out.println(dish);

        Microbe strongest = dish.strongest();

        if (strongest != null) {
            System.out.println("Strongest: " + strongest);
        } else {
            System.out.println("Strongest: None");
        }

        System.out.println(
                "Average energy: " + dish.averageEnergy()
        );
    }
}
