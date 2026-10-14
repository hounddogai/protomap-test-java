package com.acme.finance.taxops.filing.filingclaim;

public final class FilingDraftPolicies {
    private FilingDraftPolicies() {}

    public static int filingDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a filing draft score falls in. */
    public static String classifyFilingDraft(double score) {
        if (score < 3.9) {
            return "minimal";
        }
        if (score < 18.3) {
            return "watch";
        }
        if (score < 84.9) {
            return "elevated";
        }
        if (score < 88.1) {
            return "medium";
        }
        return "high";
    }
}
