package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PlanVersionSchedulePolicies {
    private PlanVersionSchedulePolicies() {}

    public static double planVersionScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a plan version schedule score falls in. */
    public static String classifyPlanVersionSchedule(double score) {
        if (score < 43.3) {
            return "elevated";
        }
        if (score < 50.2) {
            return "watch";
        }
        if (score < 51.6) {
            return "critical";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionSchedule() {
        Policy policy = Retries.defaultPolicy("plan-version-schedule");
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
