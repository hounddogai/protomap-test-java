package com.acme.finance.cashmgmt.forecast.forecastreservation;

public final class RegionalForecastReservations {
    private RegionalForecastReservations() {}

    /** Starts a regional forecast reservation in status open. */
    public static RegionalForecastReservation newRegionalForecastReservation(String code, String name) {
        return new RegionalForecastReservation(code, name, 0, 0.0, 0, 0.0, 0.0, RegionalForecastReservationStatus.OPEN);
    }
}
