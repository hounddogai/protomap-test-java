package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;
import java.util.Locale;

public final class CashPositionBudgetPolicies {
    private CashPositionBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 81354.0, in order. */
    public static int cashPositionBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81354.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a cash position budget code in its canonical CPB- form. */
    public static String normalizeCashPositionBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPB-")) {
            return clean;
        }
        return String.format("CPB-%s", clean.replace(" ", "-"));
    }
}
