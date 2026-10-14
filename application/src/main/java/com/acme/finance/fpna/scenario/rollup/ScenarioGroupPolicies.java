package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScenarioGroupPolicies {
    private ScenarioGroupPolicies() {}

    /** Counts how many amounts fit in a budget of 20829.0, in order. */
    public static int scenarioGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20829.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double scenarioGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
