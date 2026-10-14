package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalDriverVariancePolicies {
    private SeasonalDriverVariancePolicies() {}

    public static String seasonalDriverVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double seasonalDriverVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 13370.0, in order. */
    public static int seasonalDriverVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13370.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
