package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReceiptDigestPolicies {
    private ReceiptDigestPolicies() {}

    public static double receiptDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String receiptDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a receipt digest code in its canonical RD- form. */
    public static String normalizeReceiptDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RD-")) {
            return clean;
        }
        return String.format("RD-%s", clean.replace(" ", "-"));
    }
}
