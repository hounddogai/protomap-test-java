package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AmortizationRulePolicies {
    private AmortizationRulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationRule() {
        Policy policy = Retries.defaultPolicy("amortization-rule");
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

    public static double amortizationRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String amortizationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a amortization rule score falls in. */
    public static String classifyAmortizationRule(double score) {
        if (score < 9.8) {
            return "low";
        }
        if (score < 13.6) {
            return "minimal";
        }
        if (score < 66.3) {
            return "high";
        }
        if (score < 95.1) {
            return "watch";
        }
        return "elevated";
    }
}
