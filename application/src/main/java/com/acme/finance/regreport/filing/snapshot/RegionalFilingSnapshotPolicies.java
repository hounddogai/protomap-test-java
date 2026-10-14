package com.acme.finance.regreport.filing.snapshot;

import java.util.List;
import java.util.Locale;

public final class RegionalFilingSnapshotPolicies {
    private RegionalFilingSnapshotPolicies() {}

    /** Puts a regional filing snapshot code in its canonical RFS- form. */
    public static String normalizeRegionalFilingSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFS-")) {
            return clean;
        }
        return String.format("RFS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 5824.0, in order. */
    public static int regionalFilingSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5824.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
