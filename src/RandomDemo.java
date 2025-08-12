public class RandomDemo {


    public static int getRandomNumber(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }


    public static String flipCoin() {
        if (Math.random() < 0.5) {
            return "Heads";
        } else {
            return "Tails";
        }
    }

    public static int rollDice() {
        return (int) (Math.random() * 6 + 1);
    }

    public static int spinWheel() {
        return (int) (Math.random() * 8 + 1);
    }

    public static int getPick() {
        return (int) (Math.random() * 99 + 1);
    }


    public static void main(String[] args) {
        int result = getRandomNumber(1, 20);
        System.out.println("Random number between 1 and 20: " + result);
        System.out.println("Coin flip: " + flipCoin());
        System.out.println("You rolled a " + rollDice());
        System.out.println("Spinner result: " + spinWheel());
        System.out.println("Your lottery picks:");
        for (int i = 0; i < 5; i++) {
            System.out.println(getPick());
        }
    }
}