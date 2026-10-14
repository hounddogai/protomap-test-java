package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;
import java.util.Locale;

public final class ReconciliationEstimatePolicies {
    private ReconciliationEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 81287.0, in order. */
    public static int reconciliationEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81287.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a reconciliation estimate code in its canonical RE- form. */
    public static String normalizeReconciliationEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RE-")) {
            return clean;
        }
        return String.format("RE-%s", clean.replace(" ", "-"));
    }
}
