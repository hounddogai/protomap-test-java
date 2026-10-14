package com.acme.finance.fpna.planversion.request;

public final class PlanVersionScores {
    private PlanVersionScores() {}

    /** Starts a plan version score in status open. */
    public static PlanVersionScore newPlanVersionScore(String code, String label) {
        return new PlanVersionScore(code, label, 0.0, 0, 0.0, 0, 0, "", 0.0, 0, PlanVersionScoreStatus.OPEN);
    }
}
