class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        ArrayDeque<Integer> stud = new ArrayDeque<>();
        for (int s : students) {
            stud.addLast(s);
        }

        int j = 0;
        int size = stud.size();
        int student = 0;

        int rotations = 0;
        while (!stud.isEmpty() && rotations < stud.size()) {
            if (stud.getFirst() == sandwiches[j]) {
                j++;
                stud.removeFirst();
                rotations = 0;
            } else {
                int tmp = stud.getFirst();
                stud.removeFirst();
                stud.addLast(tmp);
                rotations++;
            }

        }

        return stud.size();
    }
}