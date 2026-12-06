import java.util.*;
class Solution {
    public int[][] validArrangement(int[][] pairs) {
       Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> netOutDegree = new HashMap<>();

        // 1. Build adjacency list and calculate (out-degree - in-degree)
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            netOutDegree.put(u, netOutDegree.getOrDefault(u, 0) + 1);
            netOutDegree.put(v, netOutDegree.getOrDefault(v, 0) - 1);
        }

        // 2. Find the starting node (net out-degree == 1), default to first pair's start
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netOutDegree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Hierholzer's algorithm using an explicit stack to avoid recursion limits
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = graph.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.poll());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reverse post-order path and format into pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result; 
    }
}