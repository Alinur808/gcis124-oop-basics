public enum Day {

    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7);

    // field
    private int dayNumber;

    // enum constructor
    Day(int dayNumber) {
        this.dayNumber = dayNumber;
    }

    // method
    public int getDayNumber() {
        return dayNumber;
    }
}

class EnumTest {
    public static void main(String[] args) {
        Day today = Day.SUNDAY;
        System.out.println(today.getDayNumber());
    }
}
