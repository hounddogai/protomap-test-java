package com.acme.finance.fpna.planversion.item;

public final class ManualPlanVersionReservations {
    private ManualPlanVersionReservations() {}

    /** Starts a manual plan version reservation in status idle. */
    public static ManualPlanVersionReservation newManualPlanVersionReservation(String code, String title) {
        return new ManualPlanVersionReservation(
                code,
                title,
                0.0,
                0,
                "",
                0,
                "",
                "",
                0.0,
                ManualPlanVersionReservationStatus.IDLE);
    }
}
