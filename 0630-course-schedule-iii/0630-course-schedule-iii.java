class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (a, b) -> a[1] - b[1]);

        if(courses.length == 0){
            return 0;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        int sum=0;

        for(int[] course : courses){
            sum += course[0];
            pq.offer(course[0]);

            if(sum>course[1]){
                sum -= pq.poll();
            }
        }
        return pq.size();
    }
}