package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SubmissionCheckpointPolicies {
    private SubmissionCheckpointPolicies() {}

    public static double submissionCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a submission checkpoint score falls in. */
    public static String classifySubmissionCheckpoint(double score) {
        if (score < 2.7) {
            return "elevated";
        }
        if (score < 49.7) {
            return "low";
        }
        if (score < 94.8) {
            return "ok";
        }
        return "watch";
    }

    public static String submissionCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a submission checkpoint code in its canonical SC- form. */
    public static String normalizeSubmissionCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SC-")) {
            return clean;
        }
        return String.format("SC-%s", clean.replace(" ", "-"));
    }
}
