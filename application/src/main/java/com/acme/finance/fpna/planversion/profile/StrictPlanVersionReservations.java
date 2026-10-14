package com.acme.finance.fpna.planversion.profile;

public final class StrictPlanVersionReservations {
    private StrictPlanVersionReservations() {}

    /** Starts a strict plan version reservation in status draft. */
    public static StrictPlanVersionReservation newStrictPlanVersionReservation(String code, String title) {
        return new StrictPlanVersionReservation(code, title, 0, 0, "", StrictPlanVersionReservationStatus.DRAFT);
    }
}
