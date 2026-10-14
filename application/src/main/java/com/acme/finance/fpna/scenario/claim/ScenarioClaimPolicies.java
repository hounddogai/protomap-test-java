package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScenarioClaimPolicies {
    private ScenarioClaimPolicies() {}

    public static String scenarioClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 19869.0, in order. */
    public static int scenarioClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19869.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double scenarioClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
