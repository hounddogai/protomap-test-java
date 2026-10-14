package com.acme.finance.leasing.amortization.policy;

public final class GlobalAmortizationEstimates {
    private GlobalAmortizationEstimates() {}

    /** Starts a global amortization estimate in status proposed. */
    public static GlobalAmortizationEstimate newGlobalAmortizationEstimate(String code, String label) {
        return new GlobalAmortizationEstimate(
                code,
                label,
                false,
                "",
                0.0,
                "",
                0.0,
                0.0,
                0,
                0,
                GlobalAmortizationEstimateStatus.PROPOSED);
    }
}
