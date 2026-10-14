package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.List;
import java.util.Locale;

public final class SweepBundlePolicies {
    private SweepBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 34638.0, in order. */
    public static int sweepBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34638.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a sweep bundle code in its canonical SB- form. */
    public static String normalizeSweepBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SB-")) {
            return clean;
        }
        return String.format("SB-%s", clean.replace(" ", "-"));
    }
}
