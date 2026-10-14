package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalScenarioSnapshotPolicies {
    private SeasonalScenarioSnapshotPolicies() {}

    public static double seasonalScenarioSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a seasonal scenario snapshot score falls in. */
    public static String classifySeasonalScenarioSnapshot(double score) {
        if (score < 3.8) {
            return "ok";
        }
        if (score < 16.8) {
            return "watch";
        }
        if (score < 75.7) {
            return "low";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 48798.0, in order. */
    public static int seasonalScenarioSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48798.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
