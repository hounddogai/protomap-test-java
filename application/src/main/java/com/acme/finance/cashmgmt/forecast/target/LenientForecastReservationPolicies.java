package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientForecastReservationPolicies {
    private LenientForecastReservationPolicies() {}

    public static double lenientForecastReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String lenientForecastReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
