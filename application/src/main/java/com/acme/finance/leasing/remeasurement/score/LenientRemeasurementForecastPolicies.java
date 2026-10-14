package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientRemeasurementForecastPolicies {
    private LenientRemeasurementForecastPolicies() {}

    public static double lenientRemeasurementForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 18124.0, in order. */
    public static int lenientRemeasurementForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18124.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lenient remeasurement forecast score falls in. */
    public static String classifyLenientRemeasurementForecast(double score) {
        if (score < 48.2) {
            return "elevated";
        }
        if (score < 68.8) {
            return "high";
        }
        return "minimal";
    }

    public static String lenientRemeasurementForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
