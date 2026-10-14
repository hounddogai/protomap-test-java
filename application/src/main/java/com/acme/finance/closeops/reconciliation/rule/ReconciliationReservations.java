package com.acme.finance.closeops.reconciliation.rule;

public final class ReconciliationReservations {
    private ReconciliationReservations() {}

    /** Starts a reconciliation reservation in status open. */
    public static ReconciliationReservation newReconciliationReservation(String code, String name) {
        return new ReconciliationReservation(
                code,
                name,
                "",
                "",
                "",
                0.0,
                "",
                "",
                false,
                0.0,
                ReconciliationReservationStatus.OPEN);
    }
}
