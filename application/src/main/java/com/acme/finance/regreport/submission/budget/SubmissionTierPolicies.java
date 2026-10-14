package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SubmissionTierPolicies {
    private SubmissionTierPolicies() {}

    /** Names the band a submission tier score falls in. */
    public static String classifySubmissionTier(double score) {
        if (score < 6.9) {
            return "watch";
        }
        if (score < 36.0) {
            return "low";
        }
        if (score < 59.8) {
            return "minimal";
        }
        return "high";
    }

    /** Puts a submission tier code in its canonical ST- form. */
    public static String normalizeSubmissionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ST-")) {
            return clean;
        }
        return String.format("ST-%s", clean.replace(" ", "-"));
    }

    public static String submissionTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double submissionTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
