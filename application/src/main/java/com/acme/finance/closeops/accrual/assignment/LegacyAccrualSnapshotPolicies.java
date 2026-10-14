package com.acme.finance.closeops.accrual.assignment;

import java.util.List;
import java.util.Locale;

public final class LegacyAccrualSnapshotPolicies {
    private LegacyAccrualSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 25168.0, in order. */
    public static int legacyAccrualSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25168.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a legacy accrual snapshot code in its canonical LAS- form. */
    public static String normalizeLegacyAccrualSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAS-")) {
            return clean;
        }
        return String.format("LAS-%s", clean.replace(" ", "-"));
    }
}
