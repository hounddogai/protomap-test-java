package com.acme.finance.fpna.driver.snapshot;

import java.util.List;

public final class GlobalDriverMilestonePolicies {
    private GlobalDriverMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 60223.0, in order. */
    public static int globalDriverMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60223.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int globalDriverMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
