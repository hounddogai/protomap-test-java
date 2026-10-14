package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalPlanVersionPreferencePolicies {
    private GlobalPlanVersionPreferencePolicies() {}

    public static double globalPlanVersionPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 37702.0, in order. */
    public static int globalPlanVersionPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37702.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String globalPlanVersionPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
