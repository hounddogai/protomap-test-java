package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;
import java.util.Locale;

public final class SweepVariancePolicies {
    private SweepVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 68917.0, in order. */
    public static int sweepVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68917.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a sweep variance code in its canonical SV- form. */
    public static String normalizeSweepVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SV-")) {
            return clean;
        }
        return String.format("SV-%s", clean.replace(" ", "-"));
    }
}
