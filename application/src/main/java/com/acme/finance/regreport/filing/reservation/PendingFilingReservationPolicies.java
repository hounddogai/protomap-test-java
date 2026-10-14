package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingFilingReservationPolicies {
    private PendingFilingReservationPolicies() {}

    public static double pendingFilingReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending filing reservation score falls in. */
    public static String classifyPendingFilingReservation(double score) {
        if (score < 24.0) {
            return "ok";
        }
        if (score < 100.0) {
            return "critical";
        }
        return "watch";
    }
}
