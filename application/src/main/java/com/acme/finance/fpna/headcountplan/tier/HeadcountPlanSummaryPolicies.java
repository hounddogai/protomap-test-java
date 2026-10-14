package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class HeadcountPlanSummaryPolicies {
    private HeadcountPlanSummaryPolicies() {}

    public static String headcountPlanSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanSummary() {
        Policy policy = Retries.defaultPolicy("headcount-plan-summary");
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
