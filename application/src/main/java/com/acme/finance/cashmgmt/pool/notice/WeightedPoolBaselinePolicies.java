package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedPoolBaselinePolicies {
    private WeightedPoolBaselinePolicies() {}

    public static String weightedPoolBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedPoolBaseline() {
        Policy policy = Retries.defaultPolicy("weighted-pool-baseline");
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

    /** Names the band a weighted pool baseline score falls in. */
    public static String classifyWeightedPoolBaseline(double score) {
        if (score < 9.3) {
            return "elevated";
        }
        if (score < 18.8) {
            return "ok";
        }
        if (score < 83.2) {
            return "low";
        }
        if (score < 88.1) {
            return "high";
        }
        return "watch";
    }

    public static int weightedPoolBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
