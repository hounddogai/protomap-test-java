package com.acme.finance.credit.creditline.linemilestone;

import java.util.List;
import java.util.Locale;

public final class FallbackCreditLineMilestonePolicies {
    private FallbackCreditLineMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 28589.0, in order. */
    public static int fallbackCreditLineMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28589.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a fallback credit line milestone code in its canonical FCLM- form. */
    public static String normalizeFallbackCreditLineMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FCLM-")) {
            return clean;
        }
        return String.format("FCLM-%s", clean.replace(" ", "-"));
    }
}
