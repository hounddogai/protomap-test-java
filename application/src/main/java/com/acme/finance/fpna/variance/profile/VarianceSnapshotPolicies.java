package com.acme.finance.fpna.variance.profile;

import java.util.List;
import java.util.Locale;

public final class VarianceSnapshotPolicies {
    private VarianceSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 29181.0, in order. */
    public static int varianceSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29181.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a variance snapshot code in its canonical VS- form. */
    public static String normalizeVarianceSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VS-")) {
            return clean;
        }
        return String.format("VS-%s", clean.replace(" ", "-"));
    }
}
