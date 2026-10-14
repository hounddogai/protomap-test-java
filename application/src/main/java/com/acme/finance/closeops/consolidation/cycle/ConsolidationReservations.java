package com.acme.finance.closeops.consolidation.cycle;

public final class ConsolidationReservations {
    private ConsolidationReservations() {}

    /** Starts a consolidation reservation in status proposed. */
    public static ConsolidationReservation newConsolidationReservation(String code, String label) {
        return new ConsolidationReservation(
                code,
                label,
                0,
                "",
                0.0,
                "",
                false,
                ConsolidationReservationStatus.PROPOSED);
    }
}
