package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledTaxLotReservationPolicies {
    private ScheduledTaxLotReservationPolicies() {}

    public static double scheduledTaxLotReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a scheduled tax lot reservation score falls in. */
    public static String classifyScheduledTaxLotReservation(double score) {
        if (score < 41.1) {
            return "minimal";
        }
        if (score < 52.0) {
            return "low";
        }
        if (score < 67.3) {
            return "watch";
        }
        return "medium";
    }
}
