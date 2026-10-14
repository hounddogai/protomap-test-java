package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ManualCashPositionBundlePolicies {
    private ManualCashPositionBundlePolicies() {}

    public static int manualCashPositionBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualCashPositionBundle() {
        Policy policy = Retries.defaultPolicy("manual-cash-position-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String manualCashPositionBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a manual cash position bundle score falls in. */
    public static String classifyManualCashPositionBundle(double score) {
        if (score < 37.6) {
            return "minimal";
        }
        if (score < 79.1) {
            return "low";
        }
        if (score < 99.5) {
            return "critical";
        }
        return "elevated";
    }
}
