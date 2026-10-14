package com.acme.finance.revrec.performanceobligation.obligationledger;

public final class PerformanceObligationReservations {
    private PerformanceObligationReservations() {}

    /** Starts a performance obligation reservation in status open. */
    public static PerformanceObligationReservation newPerformanceObligationReservation(String code, String name) {
        return new PerformanceObligationReservation(
                code,
                name,
                false,
                0.0,
                "",
                PerformanceObligationReservationStatus.OPEN);
    }
}
