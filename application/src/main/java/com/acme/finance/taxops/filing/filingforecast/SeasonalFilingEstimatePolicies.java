package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalFilingEstimatePolicies {
    private SeasonalFilingEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 49088.0, in order. */
    public static int seasonalFilingEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49088.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String seasonalFilingEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double seasonalFilingEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
