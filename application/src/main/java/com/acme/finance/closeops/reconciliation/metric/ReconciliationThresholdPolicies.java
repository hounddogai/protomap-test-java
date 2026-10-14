package com.acme.finance.closeops.reconciliation.metric;

import java.util.Locale;

public final class ReconciliationThresholdPolicies {
    private ReconciliationThresholdPolicies() {}

    /** Puts a reconciliation threshold code in its canonical RT- form. */
    public static String normalizeReconciliationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RT-")) {
            return clean;
        }
        return String.format("RT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a reconciliation threshold score falls in. */
    public static String classifyReconciliationThreshold(double score) {
        if (score < 18.4) {
            return "minimal";
        }
        if (score < 87.9) {
            return "ok";
        }
        return "low";
    }
}
