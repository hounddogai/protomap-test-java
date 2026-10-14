package com.acme.finance.investor.capitalcall.request;

public final class SeasonalCapitalCallReservations {
    private SeasonalCapitalCallReservations() {}

    /** Starts a seasonal capital call reservation in status requested. */
    public static SeasonalCapitalCallReservation newSeasonalCapitalCallReservation(String code, String name) {
        return new SeasonalCapitalCallReservation(
                code,
                name,
                0,
                0,
                0.0,
                0.0,
                false,
                0,
                SeasonalCapitalCallReservationStatus.REQUESTED);
    }
}
