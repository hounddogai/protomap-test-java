package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundClaimPolicies {
    private FundClaimPolicies() {}

    public static String fundClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int fundClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 89171.0, in order. */
    public static int fundClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89171.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
