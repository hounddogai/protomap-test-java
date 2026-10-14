package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public final class SweepReservations {
    private SweepReservations() {}

    /** Starts a sweep reservation in status created. */
    public static SweepReservation newSweepReservation(String code, String label) {
        return new SweepReservation(code, label, "", 0, 0, 0.0, "", SweepReservationStatus.CREATED);
    }
}
