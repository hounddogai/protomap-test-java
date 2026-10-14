package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WeightedForecastBatchPolicies {
    private WeightedForecastBatchPolicies() {}

    /** Names the band a weighted forecast batch score falls in. */
    public static String classifyWeightedForecastBatch(double score) {
        if (score < 41.2) {
            return "medium";
        }
        if (score < 90.0) {
            return "high";
        }
        return "critical";
    }

    public static String weightedForecastBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 57203.0, in order. */
    public static int weightedForecastBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57203.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
