package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;
import java.util.Locale;

public final class FallbackDistributionManifestPolicies {
    private FallbackDistributionManifestPolicies() {}

    /** Puts a fallback distribution manifest code in its canonical FDM- form. */
    public static String normalizeFallbackDistributionManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FDM-")) {
            return clean;
        }
        return String.format("FDM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 41600.0, in order. */
    public static int fallbackDistributionManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41600.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
