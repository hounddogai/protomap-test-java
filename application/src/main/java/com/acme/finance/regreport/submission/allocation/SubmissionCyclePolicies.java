package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SubmissionCyclePolicies {
    private SubmissionCyclePolicies() {}

    /** Puts a submission cycle code in its canonical SC- form. */
    public static String normalizeSubmissionCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SC-")) {
            return clean;
        }
        return String.format("SC-%s", clean.replace(" ", "-"));
    }

    public static String submissionCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double submissionCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int submissionCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
