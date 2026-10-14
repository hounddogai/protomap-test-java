package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;
import java.util.Locale;

public final class CappedProvisionExceptionPolicies {
    private CappedProvisionExceptionPolicies() {}

    /** Counts how many amounts fit in a budget of 86077.0, in order. */
    public static int cappedProvisionExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86077.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a capped provision exception code in its canonical CPE- form. */
    public static String normalizeCappedProvisionExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPE-")) {
            return clean;
        }
        return String.format("CPE-%s", clean.replace(" ", "-"));
    }
}
