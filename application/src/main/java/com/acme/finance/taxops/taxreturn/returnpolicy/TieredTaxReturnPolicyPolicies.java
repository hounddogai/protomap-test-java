package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TieredTaxReturnPolicyPolicies {
    private TieredTaxReturnPolicyPolicies() {}

    public static String tieredTaxReturnPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 54383.0, in order. */
    public static int tieredTaxReturnPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54383.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double tieredTaxReturnPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
