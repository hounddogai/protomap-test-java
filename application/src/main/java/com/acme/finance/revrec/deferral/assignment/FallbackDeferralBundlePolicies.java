package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

public final class FallbackDeferralBundlePolicies {
    private FallbackDeferralBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 64617.0, in order. */
    public static int fallbackDeferralBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64617.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int fallbackDeferralBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
