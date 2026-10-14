package com.acme.finance.spendctl.receipt.plan;

import java.util.List;
import java.util.Locale;

public final class SeasonalReceiptPlanPolicies {
    private SeasonalReceiptPlanPolicies() {}

    /** Puts a seasonal receipt plan code in its canonical SRP- form. */
    public static String normalizeSeasonalReceiptPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRP-")) {
            return clean;
        }
        return String.format("SRP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 26828.0, in order. */
    public static int seasonalReceiptPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26828.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
