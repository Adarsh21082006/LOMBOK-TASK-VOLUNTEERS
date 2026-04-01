public class CarDemoWithLombok {
    public static void main(String[] args) {

        CarWithLombok CarWithLombok1 = new CarWithLombok("GLC", "Mercedes", 2023, 200000, "silver", 3);
        CarWithLombok CarWithLombok2 = new CarWithLombok("GLC", "Mercedes", 2023, 200000, "silver", 3);

        System.out.println(CarWithLombok1);
        System.out.println(CarWithLombok2);
        System.out.println(CarWithLombok1.getColor());

        int year = CarWithLombok1.getYear();

        System.out.println("Are these objects equal? " + CarWithLombok1.equals(CarWithLombok2));
        System.out.println("The HashCode of this object is: " + CarWithLombok2.hashCode());
        System.out.println("The HashCode of this object is: " + CarWithLombok1.hashCode());
    }
}