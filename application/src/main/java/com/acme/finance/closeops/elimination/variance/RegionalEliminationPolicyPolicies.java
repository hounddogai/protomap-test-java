package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalEliminationPolicyPolicies {
    private RegionalEliminationPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 85767.0, in order. */
    public static int regionalEliminationPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85767.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String regionalEliminationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
