package com.acme.finance.closeops.reconciliation.reservation;

public final class AdaptiveReconciliationReservations {
    private AdaptiveReconciliationReservations() {}

    /** Starts a adaptive reconciliation reservation in status new. */
    public static AdaptiveReconciliationReservation newAdaptiveReconciliationReservation(String code, String title) {
        return new AdaptiveReconciliationReservation(
                code,
                title,
                0,
                false,
                0.0,
                0,
                "",
                0.0,
                false,
                AdaptiveReconciliationReservationStatus.NEW);
    }
}
