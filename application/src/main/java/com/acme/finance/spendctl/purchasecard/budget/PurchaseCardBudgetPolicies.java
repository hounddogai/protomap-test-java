package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class PurchaseCardBudgetPolicies {
    private PurchaseCardBudgetPolicies() {}

    public static double purchaseCardBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String purchaseCardBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
