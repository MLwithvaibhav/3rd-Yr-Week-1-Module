public class InvertedDiamondNumber {
    
    public static void main(String[] args) {
        
        int n = 7;

        for(int i = 3; i<=n; i++){
            for(int j = 0; j<=i-3; j++){
                System.out.print(" ");
            }

            for(int j = 1; j<=n-i+1; j++){
                System.out.print(i);
            }System.out.println();
        }
    }
}
