package com.acme.finance.closeops.consolidation.profile;

import java.util.List;
import java.util.Locale;

public final class ConsolidationProposalPolicies {
    private ConsolidationProposalPolicies() {}

    /** Counts how many amounts fit in a budget of 49627.0, in order. */
    public static int consolidationProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49627.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a consolidation proposal code in its canonical CP- form. */
    public static String normalizeConsolidationProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CP-")) {
            return clean;
        }
        return String.format("CP-%s", clean.replace(" ", "-"));
    }
}
