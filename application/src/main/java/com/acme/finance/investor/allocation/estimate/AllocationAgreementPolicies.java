package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AllocationAgreementPolicies {
    private AllocationAgreementPolicies() {}

    public static double allocationAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 79416.0, in order. */
    public static int allocationAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79416.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a allocation agreement score falls in. */
    public static String classifyAllocationAgreement(double score) {
        if (score < 13.6) {
            return "medium";
        }
        if (score < 46.0) {
            return "high";
        }
        return "ok";
    }
}
