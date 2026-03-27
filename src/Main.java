import java.io.*;
import java.util.*;

public class Main {
    static class Node implements Comparable<Node> {
        int city;
        long dist;

        Node(int city, long dist) {
            this.city = city;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node other) {
            return Long.compare(this.dist, other.dist);
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();

        int tests = fs.nextInt();

        for (int t = 0; t < tests; t++) {
            int n = fs.nextInt();

            Map<String, Integer> cityIndex = new HashMap<>();
            List<List<Edge>> graph = new ArrayList<>();

            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
            }

            for (int i = 1; i <= n; i++) {
                String name = fs.next();
                cityIndex.put(name, i);

                int p = fs.nextInt();

                for (int j = 0; j < p; j++) {
                    int to = fs.nextInt();
                    int cost = fs.nextInt();
                    graph.get(i).add(new Edge(to, cost));
                }
            }

            int r = fs.nextInt();

            for (int i = 0; i < r; i++) {
                String startName = fs.next();
                String endName = fs.next();

                int start = cityIndex.get(startName);
                int end = cityIndex.get(endName);

                long result = dijkstra(start, end, graph, n);
                output.append(result).append('\n');
            }
        }

        System.out.print(output.toString());
    }

    static long dijkstra(int start, int end, List<List<Edge>> graph, int n) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        dist[start] = 0;
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            if (current.dist != dist[current.city]) {
                continue;
            }

            if (current.city == end) {
                return dist[end];
            }

            for (Edge e : graph.get(current.city)) {
                long newDist = dist[current.city] + e.cost;

                if (newDist < dist[e.to]) {
                    dist[e.to] = newDist;
                    pq.add(new Node(e.to, newDist));
                }
            }
        }

        return dist[end];
    }
}