package boj.boj2559;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Boj2559 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());

		int[] arr = new int[N];

		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}

		// 첫번째 구간
		int sum = 0;
		for (int i = 0; i < K; i++) {
			sum += arr[i];
		}
		int max = sum;

		for (int i = K; i < N; i++) {
			sum += arr[i];
			sum -= arr[i - K];
			if (sum > max) {
				max = sum;
			}
		}
		System.out.println(max);
	}
}
