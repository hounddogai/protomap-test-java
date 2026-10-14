package com.acme.finance.closeops.journal.schedule;

import java.util.List;
import java.util.Locale;

public final class AdaptiveJournalAuditPolicies {
    private AdaptiveJournalAuditPolicies() {}

    /** Puts a adaptive journal audit code in its canonical AJA- form. */
    public static String normalizeAdaptiveJournalAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AJA-")) {
            return clean;
        }
        return String.format("AJA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 76921.0, in order. */
    public static int adaptiveJournalAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76921.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
