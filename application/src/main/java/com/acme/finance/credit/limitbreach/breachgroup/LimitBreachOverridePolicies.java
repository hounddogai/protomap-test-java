package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.List;
import java.util.Locale;

public final class LimitBreachOverridePolicies {
    private LimitBreachOverridePolicies() {}

    /** Puts a limit breach override code in its canonical LBO- form. */
    public static String normalizeLimitBreachOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBO-")) {
            return clean;
        }
        return String.format("LBO-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 3642.0, in order. */
    public static int limitBreachOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3642.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
