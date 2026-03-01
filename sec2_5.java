public class sec2_5 {
    public static void main(String[] args) {
        int year = 2024;
        if ( (year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
            System.out.println("Yes, it is leap year " +year);
        }else{
            System.out.println("No, it is not a leap year " + year);
        }
    }
    
}
