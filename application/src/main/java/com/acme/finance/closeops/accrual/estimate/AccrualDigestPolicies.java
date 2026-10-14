package com.acme.finance.closeops.accrual.estimate;

import java.util.List;
import java.util.Locale;

public final class AccrualDigestPolicies {
    private AccrualDigestPolicies() {}

    /** Puts a accrual digest code in its canonical AD- form. */
    public static String normalizeAccrualDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AD-")) {
            return clean;
        }
        return String.format("AD-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 55413.0, in order. */
    public static int accrualDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55413.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
