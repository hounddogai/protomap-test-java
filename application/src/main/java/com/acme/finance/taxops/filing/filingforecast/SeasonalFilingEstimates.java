package com.acme.finance.taxops.filing.filingforecast;

public final class SeasonalFilingEstimates {
    private SeasonalFilingEstimates() {}

    /** Starts a seasonal filing estimate in status draft. */
    public static SeasonalFilingEstimate newSeasonalFilingEstimate(String code, String title) {
        return new SeasonalFilingEstimate(code, title, 0, 0.0, 0.0, 0.0, 0.0, 0.0, SeasonalFilingEstimateStatus.DRAFT);
    }
}
