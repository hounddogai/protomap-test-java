package com.acme.finance.revrec.deferral.request;

import java.util.List;

public final class DeferralRequestPolicies {
    private DeferralRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 86100.0, in order. */
    public static int deferralRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86100.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int deferralRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
