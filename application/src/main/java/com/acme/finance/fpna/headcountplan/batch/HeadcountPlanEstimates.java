package com.acme.finance.fpna.headcountplan.batch;

public final class HeadcountPlanEstimates {
    private HeadcountPlanEstimates() {}

    /** Starts a headcount plan estimate in status new. */
    public static HeadcountPlanEstimate newHeadcountPlanEstimate(String code, String label) {
        return new HeadcountPlanEstimate(code, label, 0, "", 0, 0.0, "", 0, HeadcountPlanEstimateStatus.NEW);
    }
}
