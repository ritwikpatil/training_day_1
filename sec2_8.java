public class sec2_8 {
    public static void main(String[] args) {
        int countNum = 12345, count = 0;
        int temp = countNum;
        while(temp != 0) { temp /= 10; count++; }
        System.out.println("8. Digits: " + count);
    }
    
}
