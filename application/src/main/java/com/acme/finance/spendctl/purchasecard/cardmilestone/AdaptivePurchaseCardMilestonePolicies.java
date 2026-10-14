package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;
import java.util.Locale;

public final class AdaptivePurchaseCardMilestonePolicies {
    private AdaptivePurchaseCardMilestonePolicies() {}

    /** Puts a adaptive purchase card milestone code in its canonical APCM- form. */
    public static String normalizeAdaptivePurchaseCardMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("APCM-")) {
            return clean;
        }
        return String.format("APCM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 5034.0, in order. */
    public static int adaptivePurchaseCardMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5034.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
