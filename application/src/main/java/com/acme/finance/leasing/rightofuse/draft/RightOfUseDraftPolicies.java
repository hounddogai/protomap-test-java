package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RightOfUseDraftPolicies {
    private RightOfUseDraftPolicies() {}

    public static String rightOfUseDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 771.0, in order. */
    public static int rightOfUseDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 771.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a right of use draft score falls in. */
    public static String classifyRightOfUseDraft(double score) {
        if (score < 33.1) {
            return "watch";
        }
        if (score < 52.0) {
            return "critical";
        }
        return "medium";
    }

    public static double rightOfUseDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
