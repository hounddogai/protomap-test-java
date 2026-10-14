package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LenientAccrualDigestPolicies {
    private LenientAccrualDigestPolicies() {}

    /** Puts a lenient accrual digest code in its canonical LAD- form. */
    public static String normalizeLenientAccrualDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAD-")) {
            return clean;
        }
        return String.format("LAD-%s", clean.replace(" ", "-"));
    }

    public static double lenientAccrualDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientAccrualDigest() {
        Policy policy = Retries.defaultPolicy("lenient-accrual-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String lenientAccrualDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
