package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CapitalCallCheckpointPolicies {
    private CapitalCallCheckpointPolicies() {}

    public static int capitalCallCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 76250.0, in order. */
    public static int capitalCallCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76250.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double capitalCallCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
