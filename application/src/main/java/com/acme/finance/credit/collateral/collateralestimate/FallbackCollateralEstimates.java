package com.acme.finance.credit.collateral.collateralestimate;

public final class FallbackCollateralEstimates {
    private FallbackCollateralEstimates() {}

    /** Starts a fallback collateral estimate in status planned. */
    public static FallbackCollateralEstimate newFallbackCollateralEstimate(String code, String name) {
        return new FallbackCollateralEstimate(code, name, "", "", 0, 0, "", FallbackCollateralEstimateStatus.PLANNED);
    }
}
