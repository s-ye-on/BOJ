package boj.boj11659;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Boj11659 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken()); // 숫자 갯수
		int M = Integer.parseInt(st.nextToken()); // 테스트 횟수

		int[] prefix = new int[N + 1];
		prefix[0] = 0; // 자바 int 배열 기본 값 0 이라 안해도 되지만 의도를 명시하기위해.

		st = new StringTokenizer(br.readLine());

		// O(N)
		for (int i = 1; i < N + 1; i++) {
			int sum = Integer.parseInt(st.nextToken()) + prefix[i - 1];
			prefix[i] = sum;
		}

		//O(M)
		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int start = Integer.parseInt(st.nextToken());
			int end = Integer.parseInt(st.nextToken());

			int result = prefix[end] - prefix[start-1];
			sb.append(result).append("\n");
		}
		// O(N+M)
		System.out.print(sb);
	}
}
