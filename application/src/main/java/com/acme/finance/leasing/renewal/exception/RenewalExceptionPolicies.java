package com.acme.finance.leasing.renewal.exception;

import java.util.List;
import java.util.Locale;

public final class RenewalExceptionPolicies {
    private RenewalExceptionPolicies() {}

    /** Puts a renewal exception code in its canonical RE- form. */
    public static String normalizeRenewalExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RE-")) {
            return clean;
        }
        return String.format("RE-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 43898.0, in order. */
    public static int renewalExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43898.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
