public class IncrementingDiamondPattern {

    public static void main(String[] args) {

        int n = 7;

        // Top half (Rows 1 to 5)
        for (int i = 3; i <= 7; i++) {
            int count = i - 2;
            for (int j = 0; j < count; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // Bottom half (Rows 6 to 9)
        for (int i = 6; i >= 3; i--) {
            int count = i - 2;
            for (int j = 0; j < count; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

    }
}