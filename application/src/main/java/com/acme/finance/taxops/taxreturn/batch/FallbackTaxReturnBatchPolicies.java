package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;
import java.util.Locale;

public final class FallbackTaxReturnBatchPolicies {
    private FallbackTaxReturnBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 65871.0, in order. */
    public static int fallbackTaxReturnBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65871.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a fallback tax return batch code in its canonical FTRB- form. */
    public static String normalizeFallbackTaxReturnBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FTRB-")) {
            return clean;
        }
        return String.format("FTRB-%s", clean.replace(" ", "-"));
    }
}
