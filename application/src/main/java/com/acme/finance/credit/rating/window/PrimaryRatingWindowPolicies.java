package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryRatingWindowPolicies {
    private PrimaryRatingWindowPolicies() {}

    /** Names the band a primary rating window score falls in. */
    public static String classifyPrimaryRatingWindow(double score) {
        if (score < 12.4) {
            return "minimal";
        }
        if (score < 40.5) {
            return "low";
        }
        if (score < 61.4) {
            return "elevated";
        }
        if (score < 93.0) {
            return "high";
        }
        return "ok";
    }

    public static String primaryRatingWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double primaryRatingWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 99531.0, in order. */
    public static int primaryRatingWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99531.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
