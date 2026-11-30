public enum  Directions {
    NORTH,
    SOUTH,
    EAST,
    WEST 
}

class EnumExample {
    public static void main(String[] args) {
        Directions today = Directions.EAST;
        System.out.println(today);
    }
}
