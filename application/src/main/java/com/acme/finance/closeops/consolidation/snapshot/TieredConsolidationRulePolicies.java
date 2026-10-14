package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TieredConsolidationRulePolicies {
    private TieredConsolidationRulePolicies() {}

    public static double tieredConsolidationRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String tieredConsolidationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredConsolidationRule() {
        Policy policy = Retries.defaultPolicy("tiered-consolidation-rule");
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
}
