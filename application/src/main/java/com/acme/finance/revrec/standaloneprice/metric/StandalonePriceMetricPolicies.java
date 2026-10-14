package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StandalonePriceMetricPolicies {
    private StandalonePriceMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceMetric() {
        Policy policy = Retries.defaultPolicy("standalone-price-metric");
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

    public static int standalonePriceMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a standalone price metric score falls in. */
    public static String classifyStandalonePriceMetric(double score) {
        if (score < 26.6) {
            return "low";
        }
        if (score < 77.3) {
            return "minimal";
        }
        return "elevated";
    }
}
