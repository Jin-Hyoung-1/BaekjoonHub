class Solution {
    public int solution(int[][] signals) {
        // 모든 신호등의 주기의 최소 공배수 lcm 
        int lcm = 1;
        for(int[] signal : signals) {
            
            int period = signal[0] + signal[1] + signal[2];
            lcm = get_lcm(lcm, period);
        }
        
        // 시간 t 일 때 t 가 lcm 이 될 때까지 모든 신호등이 노란불이 된 적 없다면 -1 반환
        
        int t = 1;
        while(t <= lcm) {
            
            boolean allYellow = true;
            
            for(int[] signal : signals) {
                
                int period = signal[0] + signal[1] + signal[2];
                int time = t % period;
                
                if(time <= signal[0] || time > (signal[0] + signal[1])) {
                    allYellow = false;
                    break;
                }
            }
            
            if(allYellow) return t;
            t++;
        }
        
        return -1;
    }
    
    private int get_gcb(int a, int b) {
        while(b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    private int get_lcm(int a, int b) {
        return a * b / get_gcb(a,b);
    }
}