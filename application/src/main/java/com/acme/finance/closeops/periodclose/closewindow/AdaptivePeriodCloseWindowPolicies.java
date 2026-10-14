package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;
import java.util.Locale;

public final class AdaptivePeriodCloseWindowPolicies {
    private AdaptivePeriodCloseWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 91042.0, in order. */
    public static int adaptivePeriodCloseWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91042.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive period close window code in its canonical APCW- form. */
    public static String normalizeAdaptivePeriodCloseWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("APCW-")) {
            return clean;
        }
        return String.format("APCW-%s", clean.replace(" ", "-"));
    }
}
