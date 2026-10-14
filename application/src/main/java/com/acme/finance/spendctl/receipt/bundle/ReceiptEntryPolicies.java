package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.numbers.Numbers;

public final class ReceiptEntryPolicies {
    private ReceiptEntryPolicies() {}

    /** Names the band a receipt entry score falls in. */
    public static String classifyReceiptEntry(double score) {
        if (score < 1.3) {
            return "low";
        }
        if (score < 28.8) {
            return "high";
        }
        if (score < 52.0) {
            return "critical";
        }
        if (score < 59.5) {
            return "watch";
        }
        return "elevated";
    }

    public static double receiptEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String receiptEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int receiptEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
