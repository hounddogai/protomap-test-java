package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;
import java.util.Locale;

public final class ReconciliationSlotPolicies {
    private ReconciliationSlotPolicies() {}

    /** Puts a reconciliation slot code in its canonical RS- form. */
    public static String normalizeReconciliationSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a reconciliation slot score falls in. */
    public static String classifyReconciliationSlot(double score) {
        if (score < 6.0) {
            return "ok";
        }
        if (score < 16.4) {
            return "elevated";
        }
        if (score < 68.0) {
            return "watch";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 35902.0, in order. */
    public static int reconciliationSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35902.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
