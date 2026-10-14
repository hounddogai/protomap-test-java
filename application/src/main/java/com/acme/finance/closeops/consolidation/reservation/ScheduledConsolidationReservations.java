package com.acme.finance.closeops.consolidation.reservation;

public final class ScheduledConsolidationReservations {
    private ScheduledConsolidationReservations() {}

    /** Starts a scheduled consolidation reservation in status planned. */
    public static ScheduledConsolidationReservation newScheduledConsolidationReservation(String code, String label) {
        return new ScheduledConsolidationReservation(
                code,
                label,
                "",
                0.0,
                "",
                ScheduledConsolidationReservationStatus.PLANNED);
    }
}
