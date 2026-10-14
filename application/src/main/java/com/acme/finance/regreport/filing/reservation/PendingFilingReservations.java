package com.acme.finance.regreport.filing.reservation;

public final class PendingFilingReservations {
    private PendingFilingReservations() {}

    /** Starts a pending filing reservation in status open. */
    public static PendingFilingReservation newPendingFilingReservation(String code, String name) {
        return new PendingFilingReservation(code, name, 0, 0.0, 0.0, "", 0, PendingFilingReservationStatus.OPEN);
    }
}
