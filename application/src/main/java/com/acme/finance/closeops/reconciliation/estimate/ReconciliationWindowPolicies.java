package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReconciliationWindowPolicies {
    private ReconciliationWindowPolicies() {}

    /** Puts a reconciliation window code in its canonical RW- form. */
    public static String normalizeReconciliationWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RW-")) {
            return clean;
        }
        return String.format("RW-%s", clean.replace(" ", "-"));
    }

    public static String reconciliationWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int reconciliationWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double reconciliationWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
