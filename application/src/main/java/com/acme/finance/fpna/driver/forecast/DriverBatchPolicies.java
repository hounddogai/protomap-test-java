package com.acme.finance.fpna.driver.forecast;

import java.util.List;

public final class DriverBatchPolicies {
    private DriverBatchPolicies() {}

    public static int driverBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 63754.0, in order. */
    public static int driverBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63754.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
