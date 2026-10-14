package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryForecastItemPolicies {
    private PrimaryForecastItemPolicies() {}

    public static double primaryForecastItemWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String primaryForecastItemBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 77190.0, in order. */
    public static int primaryForecastItemBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77190.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
