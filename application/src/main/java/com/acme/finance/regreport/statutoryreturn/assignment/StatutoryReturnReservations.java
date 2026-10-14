package com.acme.finance.regreport.statutoryreturn.assignment;

public final class StatutoryReturnReservations {
    private StatutoryReturnReservations() {}

    /** Starts a statutory return reservation in status proposed. */
    public static StatutoryReturnReservation newStatutoryReturnReservation(String code, String title) {
        return new StatutoryReturnReservation(
                code,
                title,
                "",
                "",
                "",
                0,
                0.0,
                "",
                0.0,
                0.0,
                StatutoryReturnReservationStatus.PROPOSED);
    }
}
