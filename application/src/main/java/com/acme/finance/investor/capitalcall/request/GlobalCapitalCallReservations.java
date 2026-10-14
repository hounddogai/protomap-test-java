package com.acme.finance.investor.capitalcall.request;

public final class GlobalCapitalCallReservations {
    private GlobalCapitalCallReservations() {}

    /** Starts a global capital call reservation in status created. */
    public static GlobalCapitalCallReservation newGlobalCapitalCallReservation(String code, String title) {
        return new GlobalCapitalCallReservation(
                code,
                title,
                0.0,
                0,
                "",
                false,
                GlobalCapitalCallReservationStatus.CREATED);
    }
}
