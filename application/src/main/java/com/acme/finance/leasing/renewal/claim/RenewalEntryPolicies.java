package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RenewalEntryPolicies {
    private RenewalEntryPolicies() {}

    /** Names the band a renewal entry score falls in. */
    public static String classifyRenewalEntry(double score) {
        if (score < 2.5) {
            return "elevated";
        }
        if (score < 78.0) {
            return "medium";
        }
        return "minimal";
    }

    public static int renewalEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String renewalEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 98376.0, in order. */
    public static int renewalEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98376.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
