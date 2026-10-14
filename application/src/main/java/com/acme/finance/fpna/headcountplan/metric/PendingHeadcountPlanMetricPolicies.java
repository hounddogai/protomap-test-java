package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingHeadcountPlanMetricPolicies {
    private PendingHeadcountPlanMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingHeadcountPlanMetric() {
        Policy policy = Retries.defaultPolicy("pending-headcount-plan-metric");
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

    public static String pendingHeadcountPlanMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a pending headcount plan metric score falls in. */
    public static String classifyPendingHeadcountPlanMetric(double score) {
        if (score < 15.3) {
            return "watch";
        }
        if (score < 33.0) {
            return "minimal";
        }
        if (score < 53.6) {
            return "ok";
        }
        if (score < 94.7) {
            return "low";
        }
        return "medium";
    }

    public static int pendingHeadcountPlanMetricSpan(int start, int end) {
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
