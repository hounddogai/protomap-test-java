package com.acme.finance.closeops.consolidation.reservation;

public final class PrimaryConsolidationReservations {
    private PrimaryConsolidationReservations() {}

    /** Starts a primary consolidation reservation in status planned. */
    public static PrimaryConsolidationReservation newPrimaryConsolidationReservation(String code, String name) {
        return new PrimaryConsolidationReservation(
                code,
                name,
                "",
                "",
                false,
                false,
                0.0,
                "",
                0.0,
                PrimaryConsolidationReservationStatus.PLANNED);
    }
}
