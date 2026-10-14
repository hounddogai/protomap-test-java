package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;
import java.util.Locale;

public final class RemeasurementMappingPolicies {
    private RemeasurementMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 33686.0, in order. */
    public static int remeasurementMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33686.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a remeasurement mapping code in its canonical RM- form. */
    public static String normalizeRemeasurementMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RM-")) {
            return clean;
        }
        return String.format("RM-%s", clean.replace(" ", "-"));
    }
}
