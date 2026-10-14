package com.acme.finance.investor.nav.slot;

import java.util.List;

public final class NavPreferencePolicies {
    private NavPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 97501.0, in order. */
    public static int navPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97501.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int navPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
