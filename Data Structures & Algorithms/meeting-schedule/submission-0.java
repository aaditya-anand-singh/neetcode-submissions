/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,(a,b)->{
            if(a.start != b.start){
                return Integer.compare(a.start,b.start);
            }
            return Integer.compare(a.end,b.end);
        } );
        for(int i = 0 ; i < intervals.size()-1; i++){
            if(intervals.get(i).end <= intervals.get(i+1).start){
                continue;
            }
            return false;
        }
        return true;
    }
}
