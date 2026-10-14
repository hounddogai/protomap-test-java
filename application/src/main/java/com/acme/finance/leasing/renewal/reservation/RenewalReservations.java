package com.acme.finance.leasing.renewal.reservation;

public final class RenewalReservations {
    private RenewalReservations() {}

    /** Starts a renewal reservation in status draft. */
    public static RenewalReservation newRenewalReservation(String code, String name) {
        return new RenewalReservation(code, name, 0, false, 0, 0.0, "", "", 0, RenewalReservationStatus.DRAFT);
    }
}
