package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.numbers.Numbers;

public final class RatingMetricPolicies {
    private RatingMetricPolicies() {}

    /** Names the band a rating metric score falls in. */
    public static String classifyRatingMetric(double score) {
        if (score < 40.8) {
            return "watch";
        }
        if (score < 46.0) {
            return "ok";
        }
        if (score < 63.8) {
            return "low";
        }
        if (score < 89.2) {
            return "high";
        }
        return "elevated";
    }

    public static String ratingMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
