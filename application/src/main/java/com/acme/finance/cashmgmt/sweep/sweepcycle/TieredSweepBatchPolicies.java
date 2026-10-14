package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredSweepBatchPolicies {
    private TieredSweepBatchPolicies() {}

    /** Puts a tiered sweep batch code in its canonical TSB- form. */
    public static String normalizeTieredSweepBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TSB-")) {
            return clean;
        }
        return String.format("TSB-%s", clean.replace(" ", "-"));
    }

    public static String tieredSweepBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredSweepBatch() {
        Policy policy = Retries.defaultPolicy("tiered-sweep-batch");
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
}
