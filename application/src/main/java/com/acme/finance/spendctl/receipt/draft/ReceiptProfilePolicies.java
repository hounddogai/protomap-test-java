package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReceiptProfilePolicies {
    private ReceiptProfilePolicies() {}

    public static String receiptProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double receiptProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a receipt profile code in its canonical RP- form. */
    public static String normalizeReceiptProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RP-")) {
            return clean;
        }
        return String.format("RP-%s", clean.replace(" ", "-"));
    }

    public static int receiptProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
