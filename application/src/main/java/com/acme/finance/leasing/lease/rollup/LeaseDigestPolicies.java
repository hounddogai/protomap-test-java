package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LeaseDigestPolicies {
    private LeaseDigestPolicies() {}

    public static String leaseDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 43973.0, in order. */
    public static int leaseDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43973.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
