import java.util.Scanner;

public class Main {

    /*
    //Opgave 1 Bank-Konto
        static double balance = 0;
    static String accountName;

    static void deposit100(){
            balance+= 100;
        }
    static void withdraw50(){
            balance-=50;
        }
    static   void printBalance(){
            System.out.println(accountName + " har: " + balance + " Kr.");
        }
    public static void main(String[] args) {
        accountName = "Malak";

        deposit100();
        deposit100();
        withdraw50();
        deposit100();
        deposit100();
        withdraw50();
        printBalance();
    }
     */

   /*
    //Opgave 2: Karakter-beregner
    static int assignmentPoints;
   static int examPoints;
    static int projectPoints;

    static void addAssignmentPoints(int points){
        assignmentPoints+= points;
    }

    static void addExamPoints (int points){
        examPoints += points;
    }

    static void addProjectPoints (int points){
        points += projectPoints;
    }

    static void printTotal(){
        int total = assignmentPoints + projectPoints + examPoints;
        System.out.println("Din score er: " + total);
    }

  public static void main(String[] args) {
       addAssignmentPoints(25);
       addExamPoints(40);
       addProjectPoints(30);
       printTotal();
   }
   */

    /*
    //Opgave 3: Pris-beregner

    static double applyDiscount(double price, double discountPercent){
       return price * (1 - discountPercent / 100);
    }

    static double addtax(double price){
        return price * 1.25;
    }

    static double calculateFinalPrice(double basePrice, double discount) {
       double afterDiscount = applyDiscount(basePrice, discount);
       double finalPrice = addtax(afterDiscount);
       return finalPrice;
    }
    public static void main(String[] args) {
        double finalprice = calculateFinalPrice(500,20);
        System.out.println("The final price is: " + finalprice);
    }
    */

   /* //Opgave 4: Statistik-beregner endte med at give op, kunne mærke jeg prøvede kigge for meget så vil hellere have den forklaret end at snyde

    static double calculateAverage(int[] numbers) {
        int total = 0;
        for (int i = 0; i < numbers.length; i++) {
            total = total + numbers[i];
        }
        return (double) total / numbers.length;
    }
}
    static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }
        static int findMin(int[] numbers){
            int min = numbers[0];
            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] < min) {
                    min = numbers[i];
                }
            }
            return min;
        }

    */

    //Ogacve 5 - debug
    public static void main(String[] args) {
        int a = 7, b = 42;
        int total = minimum(a, b);//int total for gemme værdi
        if (total == a) {//skiftet til parantes istedet for {] efter if og ændret til total fra smaller
            System.out.println(a + " is the smallest!"); // indtastet som a + istedet for d er en del af sætningen

        }
    }

    static int minimum(int a, int b) {

        int smaller;//sat den over if da d en varianbel
        if (a < b) { //lavede if else så den tager a først ellers så b
            smaller = a;
        } else {
            smaller = b;
        }
        return smaller;//fjernet int
    }
}