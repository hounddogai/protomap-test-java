package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.numbers.Numbers;

public final class SubmissionDraftPolicies {
    private SubmissionDraftPolicies() {}

    /** Names the band a submission draft score falls in. */
    public static String classifySubmissionDraft(double score) {
        if (score < 55.3) {
            return "ok";
        }
        if (score < 64.8) {
            return "elevated";
        }
        if (score < 68.7) {
            return "high";
        }
        return "medium";
    }

    public static double submissionDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
