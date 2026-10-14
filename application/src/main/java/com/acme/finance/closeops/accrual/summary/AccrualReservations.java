package com.acme.finance.closeops.accrual.summary;

public final class AccrualReservations {
    private AccrualReservations() {}

    /** Starts a accrual reservation in status created. */
    public static AccrualReservation newAccrualReservation(String code, String name) {
        return new AccrualReservation(code, name, 0.0, "", 0.0, 0.0, "", 0.0, AccrualReservationStatus.CREATED);
    }
}
