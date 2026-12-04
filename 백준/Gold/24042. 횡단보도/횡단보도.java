import java.util.*;
import java.io.*;

public class Main {

	static class Edge {
		int to, num;

		public Edge(int to, int num) {
			this.to = to;
			this.num = num;
		}
	}

	static class Node implements Comparable<Node> {
		int idx;
		long time;

		public Node(int idx, long time) {
			this.idx = idx;
			this.time = time;
		}

		@Override
		public int compareTo(Node o) {
			return Long.compare(this.time, o.time);
		}
	}

	static int N, M;

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

		StringTokenizer st = new StringTokenizer(in.readLine().trim());
		N = Integer.parseInt(st.nextToken()); // ~ 100,000
		M = Integer.parseInt(st.nextToken()); // ~ 700,000

		List<Edge>[] adjList = new ArrayList[N + 1];
		for (int i = 1; i <= N; i++) {
			adjList[i] = new ArrayList<>();
		}

		for (int i = 1; i <= M; i++) {
			st = new StringTokenizer(in.readLine().trim());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			adjList[a].add(new Edge(b, i));
			adjList[b].add(new Edge(a, i));
		}

		long minTime = 0;

		long[] distance = new long[N + 1];
		Arrays.fill(distance, Long.MAX_VALUE);

		Queue<Node> pq = new PriorityQueue<>();
		pq.offer(new Node(1, 0));
		distance[1] = 0;

		while (!pq.isEmpty()) {
			Node cur = pq.poll();

			if (cur.idx == N) {
				minTime = cur.time;
				break;
			}

			if (cur.time != distance[cur.idx])
				continue;

			for (Edge e : adjList[cur.idx]) {
				long tmp = cur.time % M;
				long t;
				if (e.num > tmp)
					t = M * (cur.time / M) + e.num;
				else 
					t = M * (cur.time / M + 1) + e.num;
				
				if (t < distance[e.to]) {
					distance[e.to] = t;
					pq.offer(new Node(e.to, t));
				}
			}

		}

		System.out.println(minTime);

	}
}