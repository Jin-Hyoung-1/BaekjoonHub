class Solution {
    public int solution(int[][] signals) {
        int n = signals.length; // 신호등 개수
        int lcm = signals[0][0] + signals[0][1] + signals[0][2]; // 최소 공배수 초기값
        int period = lcm; // 신호등 중 주기가 가장 긴 것의 주기
        
        // 최소 공배수 찾기
        for(int i = 1; i < n; i++) {
            int num1 = lcm;
            int num2 = signals[i][0] + signals[i][1] + signals[i][2];
            if(num2 > period) period = num2; // 가장 긴 주기 찾기
            
            int min = Math.min(num1, num2);
            int max = Math.max(num1, num2);
            if(max % min == 0){
                lcm = max;
                continue;
            }
            lcm = get_lcm(num1, num2);
        }
        
        
        int[] check = new int[lcm + 1];
        // 노란색인 인덱스 ++ 해서 합이 신호등 수랑 같을때 모두 노랑불이다
        
        for(int i = 0; i < n; i++) {
            for(int index = 1; index < check.length;) {
                index += signals[i][0]; // 초록불
                for(int yellow = 0 ; yellow < signals[i][1]; yellow++) {
                    check[index++]++; // 노란불 체크
                }
                index += signals[i][2]; // 빨간불
            }
            
        }
        
        for(int i = 0; i < check.length; i++ ) {
            if(check[i] == n) return i;
        }
        
        
        return -1;
    }
    
    // 최소 공배수 함수 (num1, num2 20 이하)
    public static int get_lcm(int num1, int num2) {
        if(num1 % 2 == 0 && num2 % 2 == 0) {
            return 2 * get_lcm(num1 / 2, num2 / 2);
        }
        if(num1 % 3 == 0 && num2 % 3 == 0) {
            return 3 * get_lcm(num1 / 3, num2 / 3);
        }
        if(num1 % 5 == 0 && num2 % 5 == 0) {
            return 5 * get_lcm(num1 / 5, num2 / 5);
        }
        if(num1 % 7 == 0 && num2 % 7 == 0) {
            return 7 * get_lcm(num1 / 7, num2 / 7);
        }
        return num1 * num2;
    }
}