package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;
import java.util.Locale;

public final class PurchaseCardLedgerPolicies {
    private PurchaseCardLedgerPolicies() {}

    /** Puts a purchase card ledger code in its canonical PCL- form. */
    public static String normalizePurchaseCardLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCL-")) {
            return clean;
        }
        return String.format("PCL-%s", clean.replace(" ", "-"));
    }

    public static int purchaseCardLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a purchase card ledger score falls in. */
    public static String classifyPurchaseCardLedger(double score) {
        if (score < 14.5) {
            return "low";
        }
        if (score < 22.6) {
            return "watch";
        }
        if (score < 40.1) {
            return "elevated";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 93123.0, in order. */
    public static int purchaseCardLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93123.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
