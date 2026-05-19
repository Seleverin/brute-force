import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        final int code_length = 8;

        int[] code = new int[code_length];
//        int[] code = {4,3,2,1};

        // Generate Code
        for (int i=0; i<code.length; i++){
            code[i] = (int)Math.floor(Math.random() * 10);
        }

        System.out.println("Code -------------");
        for (int i=0; i<code_length; i++){
            System.out.print(code[i] + " ");
        }
        System.out.println("\n------------------\n");

        // Guess
        increment_guess(code);

        random_guess(code);
    }

    private static void random_guess(int[] code){
        int[] code_guess = new int[code.length];

        long time_elapsed = System.currentTimeMillis();

        System.out.println("Starting Random Brute Force...");
        while(!Arrays.equals(code, code_guess)) {
            for (int i=0; i<code.length; i++){
                code_guess[i] = (int)Math.floor(Math.random() * 10);
            }
        }
        time_elapsed = System.currentTimeMillis() - time_elapsed;
        System.out.println("Random Brute Force successfully finished in " + time_elapsed / 1000.0 + " sec");
    }

    private static void increment_guess(int[] code){
        String code_str = "";
        for(int i : code){
            code_str += i;
        }

        String code_guess = "";
        int iteration = 0;

        long time_elapsed = System.currentTimeMillis();
        System.out.println("Starting Incrementing Brute Force...");

        while(!code_guess.equals(code_str)){
            code_guess = "";
            while(code_guess.length() < code.length){
                if(code_guess.isEmpty()){
                    code_guess += iteration;
                }
                else{
                    code_guess = "0" + code_guess;
                }
            }
            iteration++;
        }

        time_elapsed = System.currentTimeMillis() - time_elapsed;
        System.out.println("Incrementing Brute Force successfully finished in " + time_elapsed / 1000.0 + " sec");
    }
}