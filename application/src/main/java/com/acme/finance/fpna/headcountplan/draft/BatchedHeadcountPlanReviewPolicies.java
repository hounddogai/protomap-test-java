package com.acme.finance.fpna.headcountplan.draft;

import java.util.Locale;

public final class BatchedHeadcountPlanReviewPolicies {
    private BatchedHeadcountPlanReviewPolicies() {}

    /** Puts a batched headcount plan review code in its canonical BHPR- form. */
    public static String normalizeBatchedHeadcountPlanReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BHPR-")) {
            return clean;
        }
        return String.format("BHPR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a batched headcount plan review score falls in. */
    public static String classifyBatchedHeadcountPlanReview(double score) {
        if (score < 23.9) {
            return "low";
        }
        if (score < 91.6) {
            return "minimal";
        }
        return "ok";
    }
}
