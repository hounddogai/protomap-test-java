package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StatutoryReturnAssignmentPolicies {
    private StatutoryReturnAssignmentPolicies() {}

    public static String statutoryReturnAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 99946.0, in order. */
    public static int statutoryReturnAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99946.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double statutoryReturnAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
