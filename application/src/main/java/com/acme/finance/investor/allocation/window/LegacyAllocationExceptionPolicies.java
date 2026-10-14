package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LegacyAllocationExceptionPolicies {
    private LegacyAllocationExceptionPolicies() {}

    public static String legacyAllocationExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a legacy allocation exception score falls in. */
    public static String classifyLegacyAllocationException(double score) {
        if (score < 18.2) {
            return "low";
        }
        if (score < 75.8) {
            return "watch";
        }
        if (score < 81.6) {
            return "medium";
        }
        if (score < 92.1) {
            return "ok";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 75560.0, in order. */
    public static int legacyAllocationExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75560.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
