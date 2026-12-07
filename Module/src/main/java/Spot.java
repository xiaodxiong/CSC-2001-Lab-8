import java.util.concurrent.ThreadLocalRandom;


public record Spot(String name, double longitude, double latitude) implements Comparable<Spot>{

    public static Spot randomSpot() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        char[] name = new char[4];
        for (int i = 0; i < name.length; i++) {
            String alphabet = "abcdefghijklmnopqrstuvwxyz";
            name[i] = alphabet.charAt(rnd.nextInt(alphabet.length()));
        }
        double longitude = rnd.nextDouble(-180.0, 180.0);
        double latitude = Math.toDegrees(Math.asin(rnd.nextDouble(-1.0, 1.0)));
        return new Spot(new String(name), longitude, latitude);
    }

    @Override
    public int compareTo(Spot other) {
        if (longitude < other.longitude) return -1;
        if (longitude > other.longitude) return 1;
        return 0;
    }

    public static Spot greatestLowerBound(BST<Spot> tree, double longitude) {
        return tree.greatestLowerBound(new Spot("", 0.0, longitude));
    }
}
