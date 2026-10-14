package com.acme.finance.revrec.deferral.reservation;

public final class DeferralReservations {
    private DeferralReservations() {}

    /** Starts a deferral reservation in status proposed. */
    public static DeferralReservation newDeferralReservation(String code, String title) {
        return new DeferralReservation(
                code,
                title,
                0,
                "",
                "",
                0.0,
                0.0,
                0.0,
                0,
                "",
                0,
                DeferralReservationStatus.PROPOSED);
    }
}
