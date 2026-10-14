package com.acme.finance.taxops.nexus.digest;

import java.util.List;
import java.util.Locale;

public final class NexusDigestPolicies {
    private NexusDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 27158.0, in order. */
    public static int nexusDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27158.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a nexus digest code in its canonical ND- form. */
    public static String normalizeNexusDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ND-")) {
            return clean;
        }
        return String.format("ND-%s", clean.replace(" ", "-"));
    }
}
