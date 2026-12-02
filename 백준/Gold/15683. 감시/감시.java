import java.util.*;
import java.io.*;

public class Main {

	static final int[] dr = { 0, 1, 0, -1 };
	static final int[] dc = { 1, 0, -1, 0 };
	static final int[][] dirs = { {}, { 0 }, { 0, 2 }, { 0, 1 }, { 0, 1, 2 } };

	static class CCTV {
		int r, c, num;

		public CCTV(int r, int c, int num) {
			this.r = r;
			this.c = c;
			this.num = num;
		}
	}

	static int N, M, map[][], min;
	static List<CCTV> CCTVs;

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

		StringTokenizer st = new StringTokenizer(in.readLine().trim());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		CCTVs = new ArrayList<>();

		map = new int[N][M];
		for (int r = 0; r < N; r++) {
			st = new StringTokenizer(in.readLine().trim());
			for (int c = 0; c < M; c++) {
				int t = map[r][c] = Integer.parseInt(st.nextToken());
				if (t > 0) {
					if (t != 6) {
						CCTVs.add(new CCTV(r, c, t));
					}
				}
			}
		}

		for (CCTV cctv : CCTVs) {
			if (cctv.num == 5) {
				for (int d = 0; d < 4; d++) {
					fill(cctv.r, cctv.c, d);
				}
			}
		}

		min = N * M;

		dfs(0);

		System.out.println(min);

	}

	private static void dfs(int index) {
		if (index == CCTVs.size()) {
			min = Math.min(min, count());
			return;
		}

		CCTV cur = CCTVs.get(index);

		if (cur.num == 5) {
			dfs(index + 1);
			return;
		}

		for (int d = 0; d < 4; d++) {
			for (int dd : dirs[cur.num]) {
				fill(cur.r, cur.c, (d + dd) % 4);
			}
			dfs(index + 1);
			for (int dd : dirs[cur.num]) {
				undo(cur.r, cur.c, (d + dd) % 4);
			}
		}
	}

	private static int count() {
		int result = 0;
		for (int r = 0; r < N; r++) {
			for (int c = 0; c < M; c++) {
				if (map[r][c] == 0)
					result++;
			}
		}
		return result;
	}

	private static void undo(int r, int c, int d) {
		while (isIn(r, c) && map[r][c] != 6) {
			if (map[r][c] <= 0) {
				map[r][c]++;
			}

			r += dr[d];
			c += dc[d];
		}
	}

	private static void fill(int r, int c, int d) {
		while (isIn(r, c) && map[r][c] != 6) {
			if (map[r][c] <= 0) {
				map[r][c]--;
			}

			r += dr[d];
			c += dc[d];
		}
	}

	private static boolean isIn(int r, int c) {
		return r >= 0 && r < N && c >= 0 && c < M;
	}
}