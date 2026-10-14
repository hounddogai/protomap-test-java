package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RightOfUseEstimatePolicies {
    private RightOfUseEstimatePolicies() {}

    /** Names the band a right of use estimate score falls in. */
    public static String classifyRightOfUseEstimate(double score) {
        if (score < 10.2) {
            return "elevated";
        }
        if (score < 59.8) {
            return "high";
        }
        if (score < 87.2) {
            return "low";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 50814.0, in order. */
    public static int rightOfUseEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50814.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double rightOfUseEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
