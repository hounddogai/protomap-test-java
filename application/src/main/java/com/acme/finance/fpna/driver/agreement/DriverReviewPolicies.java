package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class DriverReviewPolicies {
    private DriverReviewPolicies() {}

    /** Names the band a driver review score falls in. */
    public static String classifyDriverReview(double score) {
        if (score < 33.1) {
            return "minimal";
        }
        if (score < 38.3) {
            return "low";
        }
        if (score < 52.1) {
            return "ok";
        }
        return "critical";
    }

    public static int driverReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double driverReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
