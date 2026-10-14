package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class NexusThresholdPolicies {
    private NexusThresholdPolicies() {}

    public static double nexusThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 98073.0, in order. */
    public static int nexusThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98073.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
