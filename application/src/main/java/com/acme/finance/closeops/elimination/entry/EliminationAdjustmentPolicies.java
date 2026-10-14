package com.acme.finance.closeops.elimination.entry;

import java.util.List;
import java.util.Locale;

public final class EliminationAdjustmentPolicies {
    private EliminationAdjustmentPolicies() {}

    /** Puts a elimination adjustment code in its canonical EA- form. */
    public static String normalizeEliminationAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EA-")) {
            return clean;
        }
        return String.format("EA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 18930.0, in order. */
    public static int eliminationAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18930.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
