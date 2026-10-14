package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptiveExposureEntryPolicies {
    private AdaptiveExposureEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 91663.0, in order. */
    public static int adaptiveExposureEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91663.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double adaptiveExposureEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
