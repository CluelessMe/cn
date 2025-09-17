import java.math.*;
import java.util.*;

class RSA {
    public static void main(String args[]) {
        int p, q, n, z, d = 0, e, i;
        int msg;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the message: ");
        msg = sc.nextInt();

        System.out.println("Enter the first prime number: ");
        p = sc.nextInt();

        System.out.println("Enter the second prime number: ");
        q = sc.nextInt();

        // ✅ Close scanner after all inputs are taken
        sc.close();

        n = p * q;
        z = (p - 1) * (q - 1);
        System.out.println("The value of z = " + z);

        // Find e
        for (e = 2; e < z; e++) {
            if (gcd(e, z) == 1) {
                break;
            }
        }
        System.out.println("The value of e = " + e);

        // Find d
        for (i = 0; i <= 9; i++) {
            int x = 1 + (i * z);
            if (x % e == 0) {
                d = x / e;
                break;
            }
        }
        System.out.println("The value of d = " + d);

        // Encryption
        BigInteger N = BigInteger.valueOf(n);
        BigInteger M = BigInteger.valueOf(msg);
        BigInteger C = M.modPow(BigInteger.valueOf(e), N);

        System.out.println("Encrypted message is : " + C);

        // Decryption
        BigInteger msgback = C.modPow(BigInteger.valueOf(d), N);
        System.out.println("Decrypted message is : " + msgback);
    }

    static int gcd(int e, int z) {
        if (e == 0)
            return z;
        else
            return gcd(z % e, e);
    }
}
