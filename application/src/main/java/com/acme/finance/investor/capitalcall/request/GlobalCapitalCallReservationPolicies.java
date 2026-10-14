package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalCapitalCallReservationPolicies {
    private GlobalCapitalCallReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 16640.0, in order. */
    public static int globalCapitalCallReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16640.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double globalCapitalCallReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String globalCapitalCallReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
