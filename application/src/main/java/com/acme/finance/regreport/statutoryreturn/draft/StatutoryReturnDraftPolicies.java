package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.List;
import java.util.Locale;

public final class StatutoryReturnDraftPolicies {
    private StatutoryReturnDraftPolicies() {}

    /** Puts a statutory return draft code in its canonical SRD- form. */
    public static String normalizeStatutoryReturnDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRD-")) {
            return clean;
        }
        return String.format("SRD-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 31097.0, in order. */
    public static int statutoryReturnDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31097.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
