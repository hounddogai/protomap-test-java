package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalRightOfUseBudgetPolicies {
    private RegionalRightOfUseBudgetPolicies() {}

    public static double regionalRightOfUseBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a regional right of use budget score falls in. */
    public static String classifyRegionalRightOfUseBudget(double score) {
        if (score < 23.1) {
            return "minimal";
        }
        if (score < 77.2) {
            return "high";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 59744.0, in order. */
    public static int regionalRightOfUseBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59744.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
