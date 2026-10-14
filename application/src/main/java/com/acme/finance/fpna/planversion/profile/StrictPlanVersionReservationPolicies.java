package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.numbers.Numbers;

public final class StrictPlanVersionReservationPolicies {
    private StrictPlanVersionReservationPolicies() {}

    public static String strictPlanVersionReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double strictPlanVersionReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int strictPlanVersionReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
