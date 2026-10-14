package com.acme.finance.fpna.headcountplan.checkpoint;

public final class HeadcountPlanReservations {
    private HeadcountPlanReservations() {}

    /** Starts a headcount plan reservation in status new. */
    public static HeadcountPlanReservation newHeadcountPlanReservation(String code, String label) {
        return new HeadcountPlanReservation(code, label, "", 0, "", HeadcountPlanReservationStatus.NEW);
    }
}
