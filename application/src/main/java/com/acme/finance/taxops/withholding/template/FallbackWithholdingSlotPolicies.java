package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FallbackWithholdingSlotPolicies {
    private FallbackWithholdingSlotPolicies() {}

    public static String fallbackWithholdingSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 33908.0, in order. */
    public static int fallbackWithholdingSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33908.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double fallbackWithholdingSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
