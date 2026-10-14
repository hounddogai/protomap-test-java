package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScenarioEstimatePolicies {
    private ScenarioEstimatePolicies() {}

    public static double scenarioEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 99075.0, in order. */
    public static int scenarioEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99075.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
