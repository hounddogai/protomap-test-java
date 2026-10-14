package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ExposureClaimPolicies {
    private ExposureClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 665.0, in order. */
    public static int exposureClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 665.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String exposureClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
