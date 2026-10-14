package com.acme.finance.taxops.taxlot.plan;

public final class ScheduledTaxLotReservations {
    private ScheduledTaxLotReservations() {}

    /** Starts a scheduled tax lot reservation in status draft. */
    public static ScheduledTaxLotReservation newScheduledTaxLotReservation(String code, String title) {
        return new ScheduledTaxLotReservation(
                code,
                title,
                0,
                0.0,
                0,
                false,
                "",
                0.0,
                "",
                0.0,
                "",
                ScheduledTaxLotReservationStatus.DRAFT);
    }
}
