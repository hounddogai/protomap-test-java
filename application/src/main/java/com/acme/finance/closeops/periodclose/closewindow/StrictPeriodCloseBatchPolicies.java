package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictPeriodCloseBatchPolicies {
    private StrictPeriodCloseBatchPolicies() {}

    public static String strictPeriodCloseBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a strict period close batch code in its canonical SPCB- form. */
    public static String normalizeStrictPeriodCloseBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCB-")) {
            return clean;
        }
        return String.format("SPCB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictPeriodCloseBatch() {
        Policy policy = Retries.defaultPolicy("strict-period-close-batch");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double strictPeriodCloseBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.0;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
