package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultReceiptCyclePolicies {
    private DefaultReceiptCyclePolicies() {}

    public static String defaultReceiptCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double defaultReceiptCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
