package com.acme.finance.regreport.filing.ledger;

public final class RegionalFilingEstimates {
    private RegionalFilingEstimates() {}

    /** Starts a regional filing estimate in status proposed. */
    public static RegionalFilingEstimate newRegionalFilingEstimate(String code, String label) {
        return new RegionalFilingEstimate(
                code,
                label,
                false,
                "",
                0.0,
                "",
                "",
                0.0,
                "",
                RegionalFilingEstimateStatus.PROPOSED);
    }
}
