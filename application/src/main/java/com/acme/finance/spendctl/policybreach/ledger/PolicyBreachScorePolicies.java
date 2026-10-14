package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PolicyBreachScorePolicies {
    private PolicyBreachScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachScore() {
        Policy policy = Retries.defaultPolicy("policy-breach-score");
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

    public static double policyBreachScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String policyBreachScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
