package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.Locale;

public final class ReconciliationBatchPolicies {
    private ReconciliationBatchPolicies() {}

    /** Puts a reconciliation batch code in its canonical RB- form. */
    public static String normalizeReconciliationBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a reconciliation batch score falls in. */
    public static String classifyReconciliationBatch(double score) {
        if (score < 33.6) {
            return "critical";
        }
        if (score < 71.7) {
            return "ok";
        }
        if (score < 74.6) {
            return "elevated";
        }
        if (score < 84.4) {
            return "high";
        }
        return "minimal";
    }

    public static int reconciliationBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
