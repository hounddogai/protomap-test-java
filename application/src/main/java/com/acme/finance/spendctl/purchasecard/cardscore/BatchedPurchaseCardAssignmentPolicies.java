package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedPurchaseCardAssignmentPolicies {
    private BatchedPurchaseCardAssignmentPolicies() {}

    /** Puts a batched purchase card assignment code in its canonical BPCA- form. */
    public static String normalizeBatchedPurchaseCardAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPCA-")) {
            return clean;
        }
        return String.format("BPCA-%s", clean.replace(" ", "-"));
    }

    public static double batchedPurchaseCardAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int batchedPurchaseCardAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
