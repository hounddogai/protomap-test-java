package com.acme.finance.regreport.template.policy;

import java.util.List;
import java.util.Locale;

public final class PendingTemplateDraftPolicies {
    private PendingTemplateDraftPolicies() {}

    public static int pendingTemplateDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 80049.0, in order. */
    public static int pendingTemplateDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80049.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending template draft code in its canonical PTD- form. */
    public static String normalizePendingTemplateDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PTD-")) {
            return clean;
        }
        return String.format("PTD-%s", clean.replace(" ", "-"));
    }
}
