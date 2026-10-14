package com.acme.finance.credit.collateral.collateralthreshold;

public final class FallbackCollateralThresholds {
    private FallbackCollateralThresholds() {}

    /** Starts a fallback collateral threshold in status idle. */
    public static FallbackCollateralThreshold newFallbackCollateralThreshold(String code, String label) {
        return new FallbackCollateralThreshold(code, label, "", 0, 0.0, 0, 0.0, FallbackCollateralThresholdStatus.IDLE);
    }
}
