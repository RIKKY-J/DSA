class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0;
        int cnt = 0;
        int cover = -1;

        for (int i = 0; i < n; i++) {
            cnt += diff[i];

            if (cnt > 0 || i <= cover) {
                continue;
            }

            ans++;
            cover = i + 2;
        }

        return ans;
    }
}