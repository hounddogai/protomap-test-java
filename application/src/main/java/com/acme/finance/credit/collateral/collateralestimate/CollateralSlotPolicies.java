package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CollateralSlotPolicies {
    private CollateralSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 4099.0, in order. */
    public static int collateralSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4099.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a collateral slot score falls in. */
    public static String classifyCollateralSlot(double score) {
        if (score < 28.0) {
            return "elevated";
        }
        if (score < 74.0) {
            return "medium";
        }
        if (score < 74.3) {
            return "watch";
        }
        if (score < 82.2) {
            return "minimal";
        }
        return "ok";
    }

    public static String collateralSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double collateralSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
