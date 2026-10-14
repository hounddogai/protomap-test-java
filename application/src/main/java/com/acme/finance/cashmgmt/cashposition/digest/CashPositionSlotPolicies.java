package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;

public final class CashPositionSlotPolicies {
    private CashPositionSlotPolicies() {}

    public static int cashPositionSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 4416.0, in order. */
    public static int cashPositionSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4416.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a cash position slot score falls in. */
    public static String classifyCashPositionSlot(double score) {
        if (score < 1.3) {
            return "elevated";
        }
        if (score < 17.9) {
            return "medium";
        }
        if (score < 31.3) {
            return "low";
        }
        return "high";
    }
}
