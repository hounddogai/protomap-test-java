package com.acme.finance.fpna.planversion.reservation;

public final class PlanVersionReservations {
    private PlanVersionReservations() {}

    /** Starts a plan version reservation in status proposed. */
    public static PlanVersionReservation newPlanVersionReservation(String code, String title) {
        return new PlanVersionReservation(
                code,
                title,
                0.0,
                "",
                "",
                "",
                "",
                "",
                0.0,
                0,
                0,
                PlanVersionReservationStatus.PROPOSED);
    }
}
