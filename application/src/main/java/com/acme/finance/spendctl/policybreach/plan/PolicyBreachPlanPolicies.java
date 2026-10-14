package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PolicyBreachPlanPolicies {
    private PolicyBreachPlanPolicies() {}

    public static String policyBreachPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double policyBreachPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachPlan() {
        Policy policy = Retries.defaultPolicy("policy-breach-plan");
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

    /** Names the band a policy breach plan score falls in. */
    public static String classifyPolicyBreachPlan(double score) {
        if (score < 11.7) {
            return "high";
        }
        if (score < 58.6) {
            return "elevated";
        }
        if (score < 86.3) {
            return "watch";
        }
        return "medium";
    }
}
