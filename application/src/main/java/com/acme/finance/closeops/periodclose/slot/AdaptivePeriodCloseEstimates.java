package com.acme.finance.closeops.periodclose.slot;

public final class AdaptivePeriodCloseEstimates {
    private AdaptivePeriodCloseEstimates() {}

    /** Starts a adaptive period close estimate in status proposed. */
    public static AdaptivePeriodCloseEstimate newAdaptivePeriodCloseEstimate(String code, String label) {
        return new AdaptivePeriodCloseEstimate(
                code,
                label,
                0,
                0,
                "",
                0,
                0.0,
                false,
                "",
                "",
                AdaptivePeriodCloseEstimateStatus.PROPOSED);
    }
}
