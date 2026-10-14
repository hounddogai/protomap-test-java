package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class PeriodCloseScorePolicies {
    private PeriodCloseScorePolicies() {}

    public static double periodCloseScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a period close score score falls in. */
    public static String classifyPeriodCloseScore(double score) {
        if (score < 16.1) {
            return "medium";
        }
        if (score < 20.9) {
            return "ok";
        }
        if (score < 45.0) {
            return "watch";
        }
        if (score < 97.5) {
            return "minimal";
        }
        return "elevated";
    }

    public static int periodCloseScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static String periodCloseScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
