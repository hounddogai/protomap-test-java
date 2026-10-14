package com.acme.finance.closeops.elimination.window;

import java.util.List;
import java.util.Locale;

public final class EliminationTargetPolicies {
    private EliminationTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 7205.0, in order. */
    public static int eliminationTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7205.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a elimination target code in its canonical ET- form. */
    public static String normalizeEliminationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ET-")) {
            return clean;
        }
        return String.format("ET-%s", clean.replace(" ", "-"));
    }
}
