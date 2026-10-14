package com.acme.finance.leasing.lease.preference;

public final class LeaseReservations {
    private LeaseReservations() {}

    /** Starts a lease reservation in status created. */
    public static LeaseReservation newLeaseReservation(String code, String name) {
        return new LeaseReservation(code, name, 0.0, 0.0, 0, 0.0, LeaseReservationStatus.CREATED);
    }
}
