package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RatingBundlePolicies {
    private RatingBundlePolicies() {}

    /** Names the band a rating bundle score falls in. */
    public static String classifyRatingBundle(double score) {
        if (score < 21.0) {
            return "high";
        }
        if (score < 76.7) {
            return "critical";
        }
        if (score < 89.6) {
            return "ok";
        }
        return "low";
    }

    /** Puts a rating bundle code in its canonical RB- form. */
    public static String normalizeRatingBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }

    public static double ratingBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
