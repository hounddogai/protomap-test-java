package com.acme.finance.fpna.planversion.versionallocation;

public final class PlanVersionEstimates {
    private PlanVersionEstimates() {}

    /** Starts a plan version estimate in status open. */
    public static PlanVersionEstimate newPlanVersionEstimate(String code, String label) {
        return new PlanVersionEstimate(code, label, false, 0, "", "", "", "", 0, PlanVersionEstimateStatus.OPEN);
    }
}
