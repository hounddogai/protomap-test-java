package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReconciliationSegmentPolicies {
    private ReconciliationSegmentPolicies() {}

    public static int reconciliationSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a reconciliation segment code in its canonical RS- form. */
    public static String normalizeReconciliationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }

    public static String reconciliationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double reconciliationSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
