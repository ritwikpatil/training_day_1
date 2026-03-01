public class sec2_9 {
    public static void main(String[] args) {
        int sNum = 123, sSum = 0;
        while(sNum != 0) { sSum += sNum % 10; sNum /= 10; }
        System.out.println("9. Sum of Digits: " + sSum);
        
    }
    
}
