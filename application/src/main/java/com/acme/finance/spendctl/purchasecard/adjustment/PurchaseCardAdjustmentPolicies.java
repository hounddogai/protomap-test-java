package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;
import java.util.Locale;

public final class PurchaseCardAdjustmentPolicies {
    private PurchaseCardAdjustmentPolicies() {}

    /** Puts a purchase card adjustment code in its canonical PCA- form. */
    public static String normalizePurchaseCardAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCA-")) {
            return clean;
        }
        return String.format("PCA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 19072.0, in order. */
    public static int purchaseCardAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19072.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
