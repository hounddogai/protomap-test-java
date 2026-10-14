package com.acme.finance.credit.covenant.rule;

public final class GlobalCovenantReservations {
    private GlobalCovenantReservations() {}

    /** Starts a global covenant reservation in status proposed. */
    public static GlobalCovenantReservation newGlobalCovenantReservation(String code, String name) {
        return new GlobalCovenantReservation(
                code,
                name,
                "",
                0,
                0,
                false,
                "",
                0,
                0.0,
                "",
                0,
                GlobalCovenantReservationStatus.PROPOSED);
    }
}
