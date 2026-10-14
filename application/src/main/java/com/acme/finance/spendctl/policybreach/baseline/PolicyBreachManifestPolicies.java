package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;
import java.util.Locale;

public final class PolicyBreachManifestPolicies {
    private PolicyBreachManifestPolicies() {}

    /** Puts a policy breach manifest code in its canonical PBM- form. */
    public static String normalizePolicyBreachManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBM-")) {
            return clean;
        }
        return String.format("PBM-%s", clean.replace(" ", "-"));
    }

    public static int policyBreachManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 44676.0, in order. */
    public static int policyBreachManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44676.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
