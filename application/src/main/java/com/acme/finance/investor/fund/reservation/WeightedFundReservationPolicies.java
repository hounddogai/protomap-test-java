package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedFundReservationPolicies {
    private WeightedFundReservationPolicies() {}

    public static double weightedFundReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted fund reservation score falls in. */
    public static String classifyWeightedFundReservation(double score) {
        if (score < 48.9) {
            return "medium";
        }
        if (score < 52.2) {
            return "ok";
        }
        if (score < 56.0) {
            return "high";
        }
        if (score < 65.7) {
            return "watch";
        }
        return "critical";
    }

    public static String weightedFundReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int weightedFundReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
