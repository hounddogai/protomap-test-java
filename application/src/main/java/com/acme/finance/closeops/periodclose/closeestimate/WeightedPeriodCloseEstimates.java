package com.acme.finance.closeops.periodclose.closeestimate;

public final class WeightedPeriodCloseEstimates {
    private WeightedPeriodCloseEstimates() {}

    /** Starts a weighted period close estimate in status requested. */
    public static WeightedPeriodCloseEstimate newWeightedPeriodCloseEstimate(String code, String title) {
        return new WeightedPeriodCloseEstimate(
                code,
                title,
                0,
                0.0,
                0,
                "",
                0,
                "",
                0,
                WeightedPeriodCloseEstimateStatus.REQUESTED);
    }
}
