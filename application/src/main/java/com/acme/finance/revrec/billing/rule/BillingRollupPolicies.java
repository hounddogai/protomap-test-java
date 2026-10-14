package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BillingRollupPolicies {
    private BillingRollupPolicies() {}

    public static String billingRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 87016.0, in order. */
    public static int billingRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87016.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
