public class RandomGenerator {
    private long a = 1664525;
    private long c = 1013904223;
    private long m = (long) Math.pow(2, 32);
    private long previous;

    public RandomGenerator(long seed) {
        this.previous = seed;
    }

    public double nextRandom() {
        previous = (a * previous + c) % m;
        return (double) previous / m;
    }

    // intervalo entre min e max
    public double nextBetween(double min, double max) {
        return min + (max - min) * nextRandom();
    }
}