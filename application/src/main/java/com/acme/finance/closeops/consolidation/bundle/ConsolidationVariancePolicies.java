package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;
import java.util.Locale;

public final class ConsolidationVariancePolicies {
    private ConsolidationVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 9255.0, in order. */
    public static int consolidationVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9255.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a consolidation variance code in its canonical CV- form. */
    public static String normalizeConsolidationVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CV-")) {
            return clean;
        }
        return String.format("CV-%s", clean.replace(" ", "-"));
    }
}
