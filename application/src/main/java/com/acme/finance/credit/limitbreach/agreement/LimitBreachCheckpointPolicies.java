package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LimitBreachCheckpointPolicies {
    private LimitBreachCheckpointPolicies() {}

    public static double limitBreachCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 83733.0, in order. */
    public static int limitBreachCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83733.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String limitBreachCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
