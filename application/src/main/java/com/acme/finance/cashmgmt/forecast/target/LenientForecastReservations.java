package com.acme.finance.cashmgmt.forecast.target;

public final class LenientForecastReservations {
    private LenientForecastReservations() {}

    /** Starts a lenient forecast reservation in status created. */
    public static LenientForecastReservation newLenientForecastReservation(String code, String label) {
        return new LenientForecastReservation(
                code,
                label,
                "",
                "",
                "",
                "",
                0,
                "",
                0,
                LenientForecastReservationStatus.CREATED);
    }
}
