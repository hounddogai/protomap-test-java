package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ReceiptRequestPolicies {
    private ReceiptRequestPolicies() {}

    public static String receiptRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double receiptRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 46788.0, in order. */
    public static int receiptRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46788.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
