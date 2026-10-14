package com.acme.finance.credit.collateral.digest;

import java.util.List;
import java.util.Locale;

public final class CollateralEntryPolicies {
    private CollateralEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 57101.0, in order. */
    public static int collateralEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57101.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a collateral entry code in its canonical CE- form. */
    public static String normalizeCollateralEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CE-")) {
            return clean;
        }
        return String.format("CE-%s", clean.replace(" ", "-"));
    }

    public static int collateralEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
