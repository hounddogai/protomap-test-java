package com.acme.finance.credit.covenant.mapping;

import java.util.List;
import java.util.Locale;

public final class CovenantRequestPolicies {
    private CovenantRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 38165.0, in order. */
    public static int covenantRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38165.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a covenant request code in its canonical CR- form. */
    public static String normalizeCovenantRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }
}
