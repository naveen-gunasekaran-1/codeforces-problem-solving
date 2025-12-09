import java.util.*;

public class A_Doremy_s_Paint_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            Map<Integer, Integer> freq = new HashMap<>();
            for (int num : a) {
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }
            
            if (freq.size() > 2) {
                System.out.println("No");
            } else if (freq.size() == 1) {
                System.out.println("Yes");
            } else {
                // Exactly 2 distinct values
                List<Integer> frequencies = new ArrayList<>(freq.values());
                int freq1 = frequencies.get(0);
                int freq2 = frequencies.get(1);
                
                if (Math.abs(freq1 - freq2) <= 1) {
                    System.out.println("Yes");
                } else {
                    System.out.println("No");
                }
            }
        }
        
        sc.close();
    }
}