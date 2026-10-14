package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;
import java.util.Locale;

public final class CashPositionBundlePolicies {
    private CashPositionBundlePolicies() {}

    /** Puts a cash position bundle code in its canonical CPB- form. */
    public static String normalizeCashPositionBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPB-")) {
            return clean;
        }
        return String.format("CPB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 66621.0, in order. */
    public static int cashPositionBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66621.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
