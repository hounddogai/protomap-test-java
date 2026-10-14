package com.acme.finance.regreport.filing.estimate;

public final class SeasonalFilingEstimates {
    private SeasonalFilingEstimates() {}

    /** Starts a seasonal filing estimate in status planned. */
    public static SeasonalFilingEstimate newSeasonalFilingEstimate(String code, String title) {
        return new SeasonalFilingEstimate(
                code,
                title,
                0,
                "",
                0.0,
                false,
                "",
                0,
                "",
                0,
                SeasonalFilingEstimateStatus.PLANNED);
    }
}
