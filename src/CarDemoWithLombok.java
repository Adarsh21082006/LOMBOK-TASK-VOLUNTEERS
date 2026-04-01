public class CarDemoWithLombok {
    public static void main(String[] args) {

        CarWithLombok CarWithLombok1 = new CarWithLombok("Model S", "Tesla", 2022, 80000, "Red", 5);
        CarWithLombok CarWithLombok2 = new CarWithLombok("Civic", "Honda", 2020, 25000, "Blue", 10);

        System.out.println(CarWithLombok1);
        System.out.println(CarWithLombok2);
        System.out.println(CarWithLombok1.getColor());

        int year = CarWithLombok1.getYear();

        System.out.println("Are these objects equal? " + CarWithLombok1.equals(CarWithLombok2));
        System.out.println("The HashCode of this object is: " + CarWithLombok2.hashCode());
        System.out.println("The HashCode of this object is: " + CarWithLombok1.hashCode());
    }
}