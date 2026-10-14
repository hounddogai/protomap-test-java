package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScenarioSummaryPolicies {
    private ScenarioSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 51391.0, in order. */
    public static int scenarioSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51391.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double scenarioSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
