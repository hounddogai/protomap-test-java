package com.acme.finance.fpna.headcountplan.claim;

public final class PrimaryHeadcountPlanEstimates {
    private PrimaryHeadcountPlanEstimates() {}

    /** Starts a primary headcount plan estimate in status new. */
    public static PrimaryHeadcountPlanEstimate newPrimaryHeadcountPlanEstimate(String code, String title) {
        return new PrimaryHeadcountPlanEstimate(
                code,
                title,
                0.0,
                "",
                0,
                0,
                "",
                0.0,
                false,
                "",
                "",
                PrimaryHeadcountPlanEstimateStatus.NEW);
    }
}
