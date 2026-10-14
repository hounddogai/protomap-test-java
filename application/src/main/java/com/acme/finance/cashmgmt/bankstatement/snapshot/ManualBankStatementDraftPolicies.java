package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public final class ManualBankStatementDraftPolicies {
    private ManualBankStatementDraftPolicies() {}

    public static int manualBankStatementDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a manual bank statement draft score falls in. */
    public static String classifyManualBankStatementDraft(double score) {
        if (score < 10.6) {
            return "elevated";
        }
        if (score < 35.2) {
            return "low";
        }
        if (score < 70.8) {
            return "watch";
        }
        if (score < 98.8) {
            return "minimal";
        }
        return "ok";
    }

    public static double manualBankStatementDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
