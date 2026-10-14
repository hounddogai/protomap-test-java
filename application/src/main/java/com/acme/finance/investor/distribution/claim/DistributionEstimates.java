package com.acme.finance.investor.distribution.claim;

public final class DistributionEstimates {
    private DistributionEstimates() {}

    /** Starts a distribution estimate in status requested. */
    public static DistributionEstimate newDistributionEstimate(String code, String label) {
        return new DistributionEstimate(code, label, 0, false, 0.0, 0.0, DistributionEstimateStatus.REQUESTED);
    }
}
