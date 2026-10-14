package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalCommitmentAssignmentPolicies {
    private SeasonalCommitmentAssignmentPolicies() {}

    /** Puts a seasonal commitment assignment code in its canonical SCA- form. */
    public static String normalizeSeasonalCommitmentAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCA-")) {
            return clean;
        }
        return String.format("SCA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a seasonal commitment assignment score falls in. */
    public static String classifySeasonalCommitmentAssignment(double score) {
        if (score < 15.4) {
            return "high";
        }
        if (score < 69.3) {
            return "ok";
        }
        if (score < 93.9) {
            return "elevated";
        }
        if (score < 94.6) {
            return "watch";
        }
        return "minimal";
    }

    public static int seasonalCommitmentAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String seasonalCommitmentAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
