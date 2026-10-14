package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingCapitalCallDraftPolicies {
    private PendingCapitalCallDraftPolicies() {}

    public static int pendingCapitalCallDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a pending capital call draft score falls in. */
    public static String classifyPendingCapitalCallDraft(double score) {
        if (score < 19.6) {
            return "minimal";
        }
        if (score < 57.8) {
            return "low";
        }
        if (score < 81.4) {
            return "medium";
        }
        return "elevated";
    }

    public static String pendingCapitalCallDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double pendingCapitalCallDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
