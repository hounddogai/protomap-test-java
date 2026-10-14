package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StatutoryReturnCheckpointPolicies {
    private StatutoryReturnCheckpointPolicies() {}

    public static double statutoryReturnCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 73644.0, in order. */
    public static int statutoryReturnCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73644.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String statutoryReturnCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
