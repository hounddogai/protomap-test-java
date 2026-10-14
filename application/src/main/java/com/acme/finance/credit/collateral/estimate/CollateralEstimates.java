package com.acme.finance.credit.collateral.estimate;

public final class CollateralEstimates {
    private CollateralEstimates() {}

    /** Starts a collateral estimate in status draft. */
    public static CollateralEstimate newCollateralEstimate(String code, String name) {
        return new CollateralEstimate(code, name, false, "", 0.0, "", 0.0, false, 0, CollateralEstimateStatus.DRAFT);
    }
}
