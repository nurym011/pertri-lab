
public class Microbe {

    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    // Constructor with all parameters
    public Microbe(String name, String species, int energy, double size) {

        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }

        if (energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }

        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
        } else {
            this.size = 1.0;
        }

        this.generation = 1;
        this.alive = true;
    }

    // Constructor with default energy and size
    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public double getSize() {
        return size;
    }

    public int getGeneration() {
        return generation;
    }

    public boolean isAlive() {
        return alive;
    }

    // Change name
    public boolean setName(String name) {

        if (name == null || name.isBlank()) {
            return false;
        }

        this.name = name;
        return true;
    }

    // Change size
    public boolean setSize(double size) {

        if (!(size >= 0.5 && size <= 10.0)) {
            return false;
        }

        this.size = size;
        return true;
    }

    // Eat food
    public boolean eat(int food) {

        if (!alive || food <= 0) {
            return false;
        }

        if (food > 100 - energy) {
            energy = 100;
        } else {
            energy += food;
        }

        return true;
    }

    // Calculate metabolism
    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    // Live one tick
    public void live() {

        if (!alive) {
            return;
        }

        energy -= metabolism();

        if (energy <= 0) {
            energy = 0;
            alive = false;
        }
    }

    // Check if microbe can divide
    public boolean canDivide() {
        return alive && energy >= 80;
    }

    // Divide into two microbes
    public Microbe divide() {

        if (!canDivide()) {
            return null;
        }

        energy = energy / 2;

        Microbe daughter = new Microbe(
                name + "-g" + (generation + 1),
                species,
                energy,
                size
        );

        daughter.generation = generation + 1;

        return daughter;
    }

    // Display information
    @Override
    public String toString() {

        String status;

        if (alive) {
            status = "alive";
        } else {
            status = "dead";
        }

        return name + " | " + species
                + " | gen " + generation
                + " | energy " + energy
                + " | size " + size
                + " | " + status;
    }
}
