public class SandwichPattern {
    public static void main(String[] args) {
        int num = 3;      // Starting number
        int spaces = 0;   // Starting leading spaces
        int count = 5;    // Starting print frequency

        // Loop through all 5 rows
        for (int i = 1; i <= 5; i++) {
            
            // 1. Print leading spaces
            for (int s = 0; s < spaces; s++) {
                System.out.print(" ");
            }

            // 2. Print the numbers
            for (int j = 0; j < count; j++) {
                System.out.print(num + " ");
            }

            // Move to the next line
            System.out.println();

            // 3. Update variables manually based on top/bottom half
            if (i < 3) {
                // Top half: numbers and spaces increase, count decreases
                num++;
                spaces++;
                count -= 2;
            } else {
                // Bottom half: numbers and spaces decrease, count increases
                num--;
                spaces--;
                count += 2;
            }
        }
    }
}
