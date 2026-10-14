package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;

public final class WeightedForecastReservations {
    private WeightedForecastReservations() {}

    /** Starts a weighted forecast reservation in status created. */
    public static WeightedForecastReservation newWeightedForecastReservation(String code, String label) {
        return new WeightedForecastReservation(
                code,
                label,
                0.0,
                "",
                0,
                new ArrayList<>(),
                0.0,
                "",
                "",
                WeightedForecastReservationStatus.CREATED);
    }
}
