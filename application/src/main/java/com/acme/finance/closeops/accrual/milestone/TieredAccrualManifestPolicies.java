package com.acme.finance.closeops.accrual.milestone;

import java.util.List;
import java.util.Locale;

public final class TieredAccrualManifestPolicies {
    private TieredAccrualManifestPolicies() {}

    /** Puts a tiered accrual manifest code in its canonical TAM- form. */
    public static String normalizeTieredAccrualManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAM-")) {
            return clean;
        }
        return String.format("TAM-%s", clean.replace(" ", "-"));
    }

    public static int tieredAccrualManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 19283.0, in order. */
    public static int tieredAccrualManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19283.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
