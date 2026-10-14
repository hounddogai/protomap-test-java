package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;
import java.util.Locale;

public final class AdaptiveNexusSummaryPolicies {
    private AdaptiveNexusSummaryPolicies() {}

    /** Puts a adaptive nexus summary code in its canonical ANS- form. */
    public static String normalizeAdaptiveNexusSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ANS-")) {
            return clean;
        }
        return String.format("ANS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 70878.0, in order. */
    public static int adaptiveNexusSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70878.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
