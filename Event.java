public class Event implements Comparable<Event> {
    public static final int CHEGADA = 0;
    public static final int PARTIDA = 1;

    public double time;
    public int type;

    public Event(double time, int type) {
        this.time = time;
        this.type = type;
    }

    @Override
    public int compareTo(Event other) {
        return Double.compare(this.time, other.time);
    }
}