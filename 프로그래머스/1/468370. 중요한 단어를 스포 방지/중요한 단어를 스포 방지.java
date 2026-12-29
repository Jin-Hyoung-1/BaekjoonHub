import java.util.*;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        // 중복 확인용 
        HashSet<String> set = new HashSet<>();
        // 미리보기 방지 안 된 메세지들
        HashSet<String> nonSpoilerSet = new HashSet<>();
        // 미리보기 방지 된 메세지들
        HashSet<String> spoilerSet = new HashSet<>();
        
        int start = 0;
        // 메세지들을 스포일러 범위에 따라 Set에 분류
        for(String word : message.split(" ")) {
            
            boolean isSpoiler = false;
            int end = start + word.length() - 1;
            
            for(int[] range : spoiler_ranges) {
                // 스포일러 범위에 포함된 단어 
                if(start <= range[1] && end >= range[0]) {
                    isSpoiler = true;
                    break;
                }
            }
            
            if(isSpoiler) spoilerSet.add(word);
            if(!isSpoiler) nonSpoilerSet.add(word);
            start = end + 2;
        }
        
        // 스포일러 된 메세지들을 nonSpoilerSet 에 포함되어 있는지 체크 후 Set 에 넣기 
        for(String word : spoilerSet){
            if(nonSpoilerSet.contains(word)) continue;
            set.add(word);
        }
        
        return set.size();
    }
}