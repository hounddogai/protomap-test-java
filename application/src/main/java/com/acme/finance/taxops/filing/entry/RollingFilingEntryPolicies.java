package com.acme.finance.taxops.filing.entry;

import java.util.List;
import java.util.Locale;

public final class RollingFilingEntryPolicies {
    private RollingFilingEntryPolicies() {}

    /** Puts a rolling filing entry code in its canonical RFE- form. */
    public static String normalizeRollingFilingEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFE-")) {
            return clean;
        }
        return String.format("RFE-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 72311.0, in order. */
    public static int rollingFilingEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72311.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
