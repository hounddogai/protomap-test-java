package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PurchaseCardAssignmentPolicies {
    private PurchaseCardAssignmentPolicies() {}

    /** Puts a purchase card assignment code in its canonical PCA- form. */
    public static String normalizePurchaseCardAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCA-")) {
            return clean;
        }
        return String.format("PCA-%s", clean.replace(" ", "-"));
    }

    public static String purchaseCardAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int purchaseCardAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
