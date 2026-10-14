package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalTaxLotForecastPolicies {
    private SeasonalTaxLotForecastPolicies() {}

    public static double seasonalTaxLotForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a seasonal tax lot forecast score falls in. */
    public static String classifySeasonalTaxLotForecast(double score) {
        if (score < 24.1) {
            return "high";
        }
        if (score < 36.9) {
            return "low";
        }
        if (score < 74.4) {
            return "minimal";
        }
        if (score < 81.7) {
            return "elevated";
        }
        return "critical";
    }
}
