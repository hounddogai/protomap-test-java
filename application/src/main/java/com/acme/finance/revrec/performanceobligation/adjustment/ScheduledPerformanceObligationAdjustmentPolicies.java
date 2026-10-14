package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.List;
import java.util.Locale;

public final class ScheduledPerformanceObligationAdjustmentPolicies {
    private ScheduledPerformanceObligationAdjustmentPolicies() {}

    /** Puts a scheduled performance obligation adjustment code in its canonical SPOA- form. */
    public static String normalizeScheduledPerformanceObligationAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPOA-")) {
            return clean;
        }
        return String.format("SPOA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 95070.0, in order. */
    public static int scheduledPerformanceObligationAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95070.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
