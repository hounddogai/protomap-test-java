package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PendingRightOfUseRequestPolicies {
    private PendingRightOfUseRequestPolicies() {}

    public static String pendingRightOfUseRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 493.0, in order. */
    public static int pendingRightOfUseRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 493.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
