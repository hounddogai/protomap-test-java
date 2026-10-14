package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WeightedForecastCyclePolicies {
    private WeightedForecastCyclePolicies() {}

    public static int weightedForecastCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 2020.0, in order. */
    public static int weightedForecastCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2020.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a weighted forecast cycle score falls in. */
    public static String classifyWeightedForecastCycle(double score) {
        if (score < 14.5) {
            return "medium";
        }
        if (score < 77.8) {
            return "critical";
        }
        if (score < 94.1) {
            return "ok";
        }
        if (score < 97.5) {
            return "high";
        }
        return "low";
    }

    public static double weightedForecastCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
