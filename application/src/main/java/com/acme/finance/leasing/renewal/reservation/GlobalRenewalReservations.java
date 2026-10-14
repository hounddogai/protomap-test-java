package com.acme.finance.leasing.renewal.reservation;

public final class GlobalRenewalReservations {
    private GlobalRenewalReservations() {}

    /** Starts a global renewal reservation in status new. */
    public static GlobalRenewalReservation newGlobalRenewalReservation(String code, String label) {
        return new GlobalRenewalReservation(code, label, 0.0, "", false, GlobalRenewalReservationStatus.NEW);
    }
}
