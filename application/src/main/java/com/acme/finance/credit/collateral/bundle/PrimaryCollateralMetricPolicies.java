package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryCollateralMetricPolicies {
    private PrimaryCollateralMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 86024.0, in order. */
    public static int primaryCollateralMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86024.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String primaryCollateralMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
