package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class HeadcountPlanReviewPolicies {
    private HeadcountPlanReviewPolicies() {}

    public static double headcountPlanReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a headcount plan review score falls in. */
    public static String classifyHeadcountPlanReview(double score) {
        if (score < 23.5) {
            return "ok";
        }
        if (score < 50.3) {
            return "critical";
        }
        return "elevated";
    }

    /** Puts a headcount plan review code in its canonical HPR- form. */
    public static String normalizeHeadcountPlanReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPR-")) {
            return clean;
        }
        return String.format("HPR-%s", clean.replace(" ", "-"));
    }

    public static String headcountPlanReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
