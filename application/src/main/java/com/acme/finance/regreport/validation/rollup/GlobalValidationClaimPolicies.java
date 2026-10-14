package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalValidationClaimPolicies {
    private GlobalValidationClaimPolicies() {}

    public static int globalValidationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static String globalValidationClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 75530.0, in order. */
    public static int globalValidationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75530.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
