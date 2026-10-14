package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalAllocationAgreementPolicies {
    private RegionalAllocationAgreementPolicies() {}

    /** Counts how many amounts fit in a budget of 92278.0, in order. */
    public static int regionalAllocationAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92278.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int regionalAllocationAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static String regionalAllocationAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double regionalAllocationAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
