public class Main {
    public static boolean isPrime(int x) {
        if (x < 2) return false;
        if (x % 2 == 0) return x == 2;
        for (int d = 3; d * d <= x; d += 2) {
            if (x % d == 0) return false;
        }
        return true;
    }

    public static int reverse(int x) {
        int r = 0;
        while (x > 0) {
            r = r * 10 + (x % 10);
            x /= 10;
        }
        return r;
    }

    public static int countUltraPrimes(int n) {
        int cnt = 0;
        for (int i = 2; i <= n; i++) {
            if (isPrime(i) && isPrime(reverse(i))) {
                cnt++;
            }
        }
        return cnt;
    }

    public static int countUltraPrimesNoPalindromes(int n) {
        int cnt = 0;
        for (int i = 2; i <= n; i++) {
            int rev = reverse(i);
            if (isPrime(i) && isPrime(rev) && i != rev) {
                cnt++;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        int n = 100;
        System.out.println(countUltraPrimes(n));
        System.out.println(countUltraPrimesNoPalindromes(n));
    }
}
