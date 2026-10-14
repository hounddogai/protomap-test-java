package com.acme.finance.investor.distribution.estimate;

public final class SeasonalDistributionEstimates {
    private SeasonalDistributionEstimates() {}

    /** Starts a seasonal distribution estimate in status draft. */
    public static SeasonalDistributionEstimate newSeasonalDistributionEstimate(String code, String title) {
        return new SeasonalDistributionEstimate(
                code,
                title,
                "",
                0.0,
                false,
                "",
                "",
                0.0,
                0,
                SeasonalDistributionEstimateStatus.DRAFT);
    }
}
