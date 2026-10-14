package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;
import java.util.Locale;

public final class ManualBillingPolicyPolicies {
    private ManualBillingPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 44434.0, in order. */
    public static int manualBillingPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44434.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a manual billing policy code in its canonical MBP- form. */
    public static String normalizeManualBillingPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MBP-")) {
            return clean;
        }
        return String.format("MBP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a manual billing policy score falls in. */
    public static String classifyManualBillingPolicy(double score) {
        if (score < 16.1) {
            return "minimal";
        }
        if (score < 34.3) {
            return "medium";
        }
        if (score < 37.4) {
            return "low";
        }
        if (score < 61.0) {
            return "critical";
        }
        return "watch";
    }

    public static int manualBillingPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
