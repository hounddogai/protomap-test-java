package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CommitmentAssignmentPolicies {
    private CommitmentAssignmentPolicies() {}

    /** Names the band a commitment assignment score falls in. */
    public static String classifyCommitmentAssignment(double score) {
        if (score < 36.9) {
            return "medium";
        }
        if (score < 64.9) {
            return "minimal";
        }
        if (score < 98.5) {
            return "critical";
        }
        return "ok";
    }

    /** Puts a commitment assignment code in its canonical CA- form. */
    public static String normalizeCommitmentAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    public static double commitmentAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
