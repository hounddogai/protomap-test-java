package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PeriodCloseRollupPolicies {
    private PeriodCloseRollupPolicies() {}

    public static int periodCloseRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a period close rollup score falls in. */
    public static String classifyPeriodCloseRollup(double score) {
        if (score < 2.0) {
            return "medium";
        }
        if (score < 40.2) {
            return "minimal";
        }
        if (score < 52.4) {
            return "watch";
        }
        return "low";
    }

    public static String periodCloseRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseRollup() {
        Policy policy = Retries.defaultPolicy("period-close-rollup");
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
}
