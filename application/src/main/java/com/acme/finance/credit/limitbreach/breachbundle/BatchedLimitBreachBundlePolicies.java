package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedLimitBreachBundlePolicies {
    private BatchedLimitBreachBundlePolicies() {}

    /** Puts a batched limit breach bundle code in its canonical BLBB- form. */
    public static String normalizeBatchedLimitBreachBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BLBB-")) {
            return clean;
        }
        return String.format("BLBB-%s", clean.replace(" ", "-"));
    }

    public static double batchedLimitBreachBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int batchedLimitBreachBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
