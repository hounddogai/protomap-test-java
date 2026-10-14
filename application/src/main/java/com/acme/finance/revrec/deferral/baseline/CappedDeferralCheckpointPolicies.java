package com.acme.finance.revrec.deferral.baseline;

import java.util.List;
import java.util.Locale;

public final class CappedDeferralCheckpointPolicies {
    private CappedDeferralCheckpointPolicies() {}

    /** Puts a capped deferral checkpoint code in its canonical CDC- form. */
    public static String normalizeCappedDeferralCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CDC-")) {
            return clean;
        }
        return String.format("CDC-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 8585.0, in order. */
    public static int cappedDeferralCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8585.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
