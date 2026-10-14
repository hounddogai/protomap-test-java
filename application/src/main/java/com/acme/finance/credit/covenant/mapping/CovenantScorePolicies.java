package com.acme.finance.credit.covenant.mapping;

import java.util.List;
import java.util.Locale;

public final class CovenantScorePolicies {
    private CovenantScorePolicies() {}

    /** Puts a covenant score code in its canonical CS- form. */
    public static String normalizeCovenantScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CS-")) {
            return clean;
        }
        return String.format("CS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 58499.0, in order. */
    public static int covenantScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58499.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
