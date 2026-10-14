package com.acme.finance.taxops.nexus.score;

import java.util.List;

public final class NexusWindowPolicies {
    private NexusWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 52350.0, in order. */
    public static int nexusWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52350.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int nexusWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
