import java.util.*;
import java.io.*;

public class Main {

	static int N, K, P, X, count, display[], change[][];

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(in.readLine());

		N = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());
		P = Integer.parseInt(st.nextToken());
		X = Integer.parseInt(st.nextToken());

		display = new int[K];
		for (int i = 0; i < K; i++) {
			display[K - 1 - i] = X % 10;
			X /= 10;
		}

		/**
		 *  1 
		 * 2 3 
		 *  4 
		 * 5 6 
		 *  7
		 * 
		 * 1110111 
		 * 0010010 
		 * 1011101 
		 * 1011011 
		 * 0111010 
		 * 1101011 
		 * 1101111 
		 * 1010010 
		 * 1111111
		 * 1111011
		 * 
		 */

		int[] segment = new int[] { 
				0b1110111, 
				0b0010010, 
				0b1011101, 
				0b1011011, 
				0b0111010, 
				0b1101011, 
				0b1101111,
				0b1010010, 
				0b1111111, 
				0b1111011 
				};

		change = new int[10][10];
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				change[i][j] = Integer.bitCount(segment[i] ^ segment[j]);
			}
		}
		
		count = 0;
		
		dfs(0, P);

		System.out.println(count);

	}

	private static void dfs(int index, int left) {
		if (index == K) {
			int floor = toInt();
			if (N >= floor && floor > 0 && left < P)
				count++;
			return;
		}
		
		for (int i = 0; i < 10; i++) {
			int changing = change[display[index]][i];
			if (left >= changing) {
				int original = display[index];
				display[index] = i;
				dfs(index + 1, left - changing);
				display[index] = original;
			}
		}
	}

	private static int toInt() {
		int result = 0;
		for (int i = 0; i < K; i++) {
			result *= 10;
			result += display[i];
		}
		return result;
	}
}