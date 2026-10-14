package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingCashPositionRequestPolicies {
    private PendingCashPositionRequestPolicies() {}

    /** Names the band a pending cash position request score falls in. */
    public static String classifyPendingCashPositionRequest(double score) {
        if (score < 43.7) {
            return "elevated";
        }
        if (score < 55.9) {
            return "high";
        }
        return "minimal";
    }

    public static double pendingCashPositionRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String pendingCashPositionRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
