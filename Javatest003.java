public class Javatest003 {

    static final int ROWS = 6;

    public static void main(String[] args) {

        for (int i = 1; i <= ROWS; i++) {
            int value = i % 2 == 1 ? 1 : 0;

            for (int j = 1; j <= i; j++) {
                System.out.print(value + " ");
                value = value == 1 ? 0 : 1;
            }

            System.out.println();
        }
    }
}