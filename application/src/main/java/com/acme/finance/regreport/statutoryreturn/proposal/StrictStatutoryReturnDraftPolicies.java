package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;
import java.util.Locale;

public final class StrictStatutoryReturnDraftPolicies {
    private StrictStatutoryReturnDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 45741.0, in order. */
    public static int strictStatutoryReturnDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45741.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a strict statutory return draft code in its canonical SSRD- form. */
    public static String normalizeStrictStatutoryReturnDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSRD-")) {
            return clean;
        }
        return String.format("SSRD-%s", clean.replace(" ", "-"));
    }
}
