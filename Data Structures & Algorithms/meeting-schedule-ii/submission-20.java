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
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();
        if(n == 0){
            return 0;
        }
        Comparator<Interval> comp1 = Comparator.comparingInt(x -> x.start);
        intervals.sort(comp1);

        Comparator<Interval> comp2 = Comparator.comparingInt((Interval x) -> x.end);

        PriorityQueue<Interval> queue = new PriorityQueue<>(comp2);

        queue.add(intervals.get(0));
        int ans = 1;

        for(int i = 1; i < n; i++){
            Interval interval = intervals.get(i);
            int start = interval.start;
            int end = interval.end;

            if(!queue.isEmpty() && start < queue.peek().end){
                // no meeting room is available
                // need to create a new meeting room
                ans += 1;
            }else{
                // that meeting room (on the top of queue can be reassigned to the current meeting)
                queue.poll();
            }
            queue.add(interval);
        }
        return ans;

    }
}
