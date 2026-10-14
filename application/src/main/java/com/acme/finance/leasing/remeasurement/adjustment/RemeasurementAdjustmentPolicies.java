package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;
import java.util.Locale;

public final class RemeasurementAdjustmentPolicies {
    private RemeasurementAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 20592.0, in order. */
    public static int remeasurementAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20592.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a remeasurement adjustment code in its canonical RA- form. */
    public static String normalizeRemeasurementAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }

    public static int remeasurementAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
