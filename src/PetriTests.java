
public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    // Helper method
    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        System.out.println("========== PETRI TESTS ==========");

        // NORMAL CASES

        Microbe m1 = new Microbe("Bob", "E.coli", 50, 1.0);

        check("Normal constructor",
                m1.getEnergy() == 50);

        check("Normal metabolism",
                m1.metabolism() == 3);

        check("Normal eat",
                m1.eat(20) && m1.getEnergy() == 70);

        // BOUNDARY CASES

        Microbe m2 = new Microbe("Tiny", "Bacillus", 0, 0.5);

        check("Energy zero is valid",
                m2.getEnergy() == 0 && m2.isAlive());

        check("Minimum size is valid",
                m2.getSize() == 0.5);

        Microbe m3 = new Microbe("Big", "E.coli", 100, 10.0);

        check("Maximum size is valid",
                m3.getSize() == 10.0);

        m3.eat(1000);

        check("Energy cannot exceed 100",
                m3.getEnergy() == 100);

        // INVALID CASES

        Microbe m4 = new Microbe("", "E.coli", 500, -3);

        check("Invalid name replaced",
                m4.getName().equals("microbe"));

        check("Invalid energy replaced",
                m4.getEnergy() == 50);

        check("Invalid size replaced",
                m4.getSize() == 1.0);

        check("NaN size rejected",
                !m4.setSize(Double.NaN));

        // DIVISION TEST

        Microbe parent = new Microbe("Parent", "E.coli", 80, 1.0);

        Microbe daughter = parent.divide();

        check("Division creates daughter",
                daughter != null);

        check("Parent and daughter energy",
                parent.getEnergy() == 40 &&
                        daughter.getEnergy() == 40);

        check("Daughter generation",
                daughter.getGeneration() == 2);

        // PETRI DISH TEST

        PetriDish dish = new PetriDish("Test Dish", 5);

        check("Add microbe",
                dish.add(new Microbe("Test", "E.coli")));

        check("Dish count",
                dish.getCount() == 1);

        check("Invalid index returns null",
                dish.get(-1) == null);

        // FINAL RESULTS

        System.out.println("\n========== TEST RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
