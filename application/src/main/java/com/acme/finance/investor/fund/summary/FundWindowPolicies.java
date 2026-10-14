package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FundWindowPolicies {
    private FundWindowPolicies() {}

    public static int fundWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a fund window score falls in. */
    public static String classifyFundWindow(double score) {
        if (score < 36.3) {
            return "elevated";
        }
        if (score < 38.1) {
            return "critical";
        }
        if (score < 41.9) {
            return "medium";
        }
        if (score < 44.0) {
            return "minimal";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFundWindow() {
        Policy policy = Retries.defaultPolicy("fund-window");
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
}
