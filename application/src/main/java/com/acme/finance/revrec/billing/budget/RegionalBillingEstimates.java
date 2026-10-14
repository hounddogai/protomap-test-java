package com.acme.finance.revrec.billing.budget;

public final class RegionalBillingEstimates {
    private RegionalBillingEstimates() {}

    /** Starts a regional billing estimate in status created. */
    public static RegionalBillingEstimate newRegionalBillingEstimate(String code, String label) {
        return new RegionalBillingEstimate(
                code,
                label,
                "",
                "",
                0.0,
                0,
                0,
                0,
                false,
                "",
                RegionalBillingEstimateStatus.CREATED);
    }
}
