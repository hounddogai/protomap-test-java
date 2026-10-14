package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictRemeasurementBudgetPolicies {
    private StrictRemeasurementBudgetPolicies() {}

    public static double strictRemeasurementBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int strictRemeasurementBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a strict remeasurement budget code in its canonical SRB- form. */
    public static String normalizeStrictRemeasurementBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRB-")) {
            return clean;
        }
        return String.format("SRB-%s", clean.replace(" ", "-"));
    }
}
