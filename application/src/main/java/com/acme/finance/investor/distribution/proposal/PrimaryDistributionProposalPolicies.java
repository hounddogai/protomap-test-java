package com.acme.finance.investor.distribution.proposal;

import java.util.List;
import java.util.Locale;

public final class PrimaryDistributionProposalPolicies {
    private PrimaryDistributionProposalPolicies() {}

    /** Counts how many amounts fit in a budget of 89615.0, in order. */
    public static int primaryDistributionProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89615.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a primary distribution proposal code in its canonical PDP- form. */
    public static String normalizePrimaryDistributionProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDP-")) {
            return clean;
        }
        return String.format("PDP-%s", clean.replace(" ", "-"));
    }
}
