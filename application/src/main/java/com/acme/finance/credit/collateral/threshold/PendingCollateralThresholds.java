package com.acme.finance.credit.collateral.threshold;

public final class PendingCollateralThresholds {
    private PendingCollateralThresholds() {}

    /** Starts a pending collateral threshold in status planned. */
    public static PendingCollateralThreshold newPendingCollateralThreshold(String code, String label) {
        return new PendingCollateralThreshold(code, label, 0, 0.0, "", 0, 0, PendingCollateralThresholdStatus.PLANNED);
    }
}
