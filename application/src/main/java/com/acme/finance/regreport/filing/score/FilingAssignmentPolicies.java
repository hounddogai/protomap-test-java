package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FilingAssignmentPolicies {
    private FilingAssignmentPolicies() {}

    /** Puts a filing assignment code in its canonical FA- form. */
    public static String normalizeFilingAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FA-")) {
            return clean;
        }
        return String.format("FA-%s", clean.replace(" ", "-"));
    }

    public static int filingAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static double filingAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a filing assignment score falls in. */
    public static String classifyFilingAssignment(double score) {
        if (score < 52.6) {
            return "minimal";
        }
        if (score < 65.1) {
            return "low";
        }
        if (score < 69.5) {
            return "critical";
        }
        if (score < 95.5) {
            return "medium";
        }
        return "watch";
    }
}
