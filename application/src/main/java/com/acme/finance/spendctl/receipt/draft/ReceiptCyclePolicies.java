package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class ReceiptCyclePolicies {
    private ReceiptCyclePolicies() {}

    public static String receiptCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double receiptCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
