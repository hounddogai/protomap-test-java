package com.acme.finance.fpna.variance.draft;

public final class VarianceEstimates {
    private VarianceEstimates() {}

    /** Starts a variance estimate in status idle. */
    public static VarianceEstimate newVarianceEstimate(String code, String title) {
        return new VarianceEstimate(code, title, 0, 0.0, "", 0, VarianceEstimateStatus.IDLE);
    }
}
