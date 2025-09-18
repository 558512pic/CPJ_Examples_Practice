public class DogTester {
        public static void main(String[] arg) {
            Dog choy = new Dog("Bark Choy", "Woof");
            System.out.println(choy);
            choy.speak();
            System.out.println(Dog.GENUS);
        }
}
