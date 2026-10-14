package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;
import java.util.Locale;

public final class GlobalPoolMilestonePolicies {
    private GlobalPoolMilestonePolicies() {}

    /** Puts a global pool milestone code in its canonical GPM- form. */
    public static String normalizeGlobalPoolMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GPM-")) {
            return clean;
        }
        return String.format("GPM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 51615.0, in order. */
    public static int globalPoolMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51615.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
