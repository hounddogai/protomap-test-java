package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedLeaseMilestonePolicies {
    private BatchedLeaseMilestonePolicies() {}

    /** Puts a batched lease milestone code in its canonical BLM- form. */
    public static String normalizeBatchedLeaseMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BLM-")) {
            return clean;
        }
        return String.format("BLM-%s", clean.replace(" ", "-"));
    }

    public static int batchedLeaseMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedLeaseMilestone() {
        Policy policy = Retries.defaultPolicy("batched-lease-milestone");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String batchedLeaseMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
