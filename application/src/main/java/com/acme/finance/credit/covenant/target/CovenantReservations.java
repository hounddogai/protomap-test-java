package com.acme.finance.credit.covenant.target;

public final class CovenantReservations {
    private CovenantReservations() {}

    /** Starts a covenant reservation in status requested. */
    public static CovenantReservation newCovenantReservation(String code, String name) {
        return new CovenantReservation(code, name, 0, "", "", "", CovenantReservationStatus.REQUESTED);
    }
}
