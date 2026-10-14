package com.acme.finance.revrec.billing.group;

import java.util.List;
import java.util.Locale;

public final class BillingGroupPolicies {
    private BillingGroupPolicies() {}

    /** Names the band a billing group score falls in. */
    public static String classifyBillingGroup(double score) {
        if (score < 20.9) {
            return "ok";
        }
        if (score < 23.7) {
            return "high";
        }
        if (score < 60.1) {
            return "minimal";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 79108.0, in order. */
    public static int billingGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79108.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a billing group code in its canonical BG- form. */
    public static String normalizeBillingGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BG-")) {
            return clean;
        }
        return String.format("BG-%s", clean.replace(" ", "-"));
    }
}
