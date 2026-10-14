package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RatingMilestonePolicies {
    private RatingMilestonePolicies() {}

    public static String ratingMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 7459.0, in order. */
    public static int ratingMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7459.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double ratingMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
