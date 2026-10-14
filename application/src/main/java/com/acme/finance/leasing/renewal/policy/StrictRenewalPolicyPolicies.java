package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictRenewalPolicyPolicies {
    private StrictRenewalPolicyPolicies() {}

    public static String strictRenewalPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 85368.0, in order. */
    public static int strictRenewalPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85368.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
