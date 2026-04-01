import java.util.PriorityQueue;

public class Simulator {

    private RandomGenerator rng;
    private PriorityQueue<Event> eventList;

    private int servers;
    private int capacity;

    private int queue = 0;
    private int busyServers = 0;

    private double currentTime = 0;
    private double lastEventTime = 0;

    private double[] stateTime;
    private int lostClients = 0;

    private int randomCount = 100000;

    public Simulator(int servers, int capacity, long seed) {
        this.servers = servers;
        this.capacity = capacity;
        this.rng = new RandomGenerator(seed);
        this.eventList = new PriorityQueue<>();
        this.stateTime = new double[capacity + 1];
    }

    public void start() {
        // Simulando que o primeiro cliente chega no tempo 2.0
        eventList.add(new Event(2.0, Event.CHEGADA));

        while (randomCount > 0 && !eventList.isEmpty()) {
            Event event = eventList.poll();

            updateStatistics(event.time);
            currentTime = event.time;

            if (event.type == Event.CHEGADA) {
                arrival();
            } else {
                departure();
            }
        }

        printResults();
    }

    private void updateStatistics(double newTime) {
        double delta = newTime - lastEventTime;
        int state = Math.min(queue, capacity);
        stateTime[state] += delta;
        lastEventTime = newTime;
    }

    private void arrival() {
        double nextArrival = currentTime + rng.nextBetween(2, 5);
        randomCount--;

        if (randomCount > 0) {
            eventList.add(new Event(nextArrival, Event.CHEGADA));
        }

        if (queue < capacity) {
            queue++;

            if (busyServers < servers) {
                busyServers++;
                scheduleDeparture();
            }
        } else {
            lostClients++;
        }
    }

    private void departure() {

        if (queue <= 0) return; 

        queue--;
        busyServers--;

        if (queue > 0) {
            busyServers++;
            scheduleDeparture();
        }
    }

    private void scheduleDeparture() {
        double serviceTime = rng.nextBetween(3, 5);
        randomCount--;

        double departureTime = currentTime + serviceTime;
        eventList.add(new Event(departureTime, Event.PARTIDA));
    }

    private void printResults() {
        double totalTime = currentTime;

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Tempo total: " + totalTime);
        System.out.println("Clientes perdidos: " + lostClients);

        System.out.println("\nEstado | Tempo | Probabilidade");

        for (int i = 0; i <= capacity; i++) {
            double prob = stateTime[i] / totalTime;
            System.out.printf("%d | %.4f | %.4f\n", i, stateTime[i], prob);
        }
    }
}