import java.util.Arrays;

class QueueExpansion {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = new Event[3];

        events[0] = new Event("Event 1");
        events[1] = new Event("Event 2");
        events[2] = new Event("Event 3");

        Event[] newEvents = growQueue(events, 6);

        System.out.println("Original Array: " + Arrays.toString(events));

        System.out.println("Expanded Array: " + Arrays.toString(newEvents));
    }
}

class Event {

    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}
