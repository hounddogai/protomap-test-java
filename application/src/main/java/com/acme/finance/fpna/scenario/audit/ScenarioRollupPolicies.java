package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class ScenarioRollupPolicies {
    private ScenarioRollupPolicies() {}

    public static double scenarioRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int scenarioRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
