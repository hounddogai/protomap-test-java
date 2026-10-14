package com.acme.finance.fpna.planversion.reservation;

public final class PlanVersionSegments {
    private PlanVersionSegments() {}

    /** Starts a plan version segment in status draft. */
    public static PlanVersionSegment newPlanVersionSegment(String code, String title) {
        return new PlanVersionSegment(code, title, "", "", "", "", "", "", 0.0, "", PlanVersionSegmentStatus.DRAFT);
    }
}
