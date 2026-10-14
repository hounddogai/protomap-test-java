package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;
import java.util.Locale;

public final class WeightedReceiptClaimPolicies {
    private WeightedReceiptClaimPolicies() {}

    /** Puts a weighted receipt claim code in its canonical WRC- form. */
    public static String normalizeWeightedReceiptClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WRC-")) {
            return clean;
        }
        return String.format("WRC-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 80481.0, in order. */
    public static int weightedReceiptClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80481.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
