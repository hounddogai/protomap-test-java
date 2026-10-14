package com.acme.finance.cashmgmt.forecast.reservation;

public final class GlobalForecastReservations {
    private GlobalForecastReservations() {}

    /** Starts a global forecast reservation in status draft. */
    public static GlobalForecastReservation newGlobalForecastReservation(String code, String name) {
        return new GlobalForecastReservation(
                code,
                name,
                0,
                "",
                0.0,
                0,
                "",
                0,
                false,
                0.0,
                0.0,
                GlobalForecastReservationStatus.DRAFT);
    }
}
