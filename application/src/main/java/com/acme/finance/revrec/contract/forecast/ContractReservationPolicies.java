package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ContractReservationPolicies {
    private ContractReservationPolicies() {}

    public static double contractReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 24819.0, in order. */
    public static int contractReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24819.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int contractReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Names the band a contract reservation score falls in. */
    public static String classifyContractReservation(double score) {
        if (score < 43.7) {
            return "minimal";
        }
        if (score < 46.0) {
            return "watch";
        }
        if (score < 46.7) {
            return "high";
        }
        if (score < 52.9) {
            return "medium";
        }
        return "low";
    }
}
