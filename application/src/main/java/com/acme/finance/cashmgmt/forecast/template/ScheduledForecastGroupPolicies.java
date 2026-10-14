package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScheduledForecastGroupPolicies {
    private ScheduledForecastGroupPolicies() {}

    public static String scheduledForecastGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 15862.0, in order. */
    public static int scheduledForecastGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15862.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
