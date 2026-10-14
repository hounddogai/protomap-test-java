package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedProvisionForecastPolicies {
    private BatchedProvisionForecastPolicies() {}

    public static String batchedProvisionForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double batchedProvisionForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 7032.0, in order. */
    public static int batchedProvisionForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7032.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int batchedProvisionForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
