package com.acme.finance.cashmgmt.forecast.summary;

import java.util.HashMap;

public final class ForecastReservations {
    private ForecastReservations() {}

    /** Starts a forecast reservation in status requested. */
    public static ForecastReservation newForecastReservation(String code, String name) {
        return new ForecastReservation(
                code,
                name,
                "",
                new HashMap<>(),
                false,
                0.0,
                ForecastReservationStatus.REQUESTED);
    }
}
