package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedForecastReservationPolicies {
    private WeightedForecastReservationPolicies() {}

    public static int weightedForecastReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static double weightedForecastReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
