package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScenarioDigestPolicies {
    private ScenarioDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 99035.0, in order. */
    public static int scenarioDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99035.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int scenarioDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static double scenarioDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
