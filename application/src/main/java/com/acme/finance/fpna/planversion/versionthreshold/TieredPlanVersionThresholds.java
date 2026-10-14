package com.acme.finance.fpna.planversion.versionthreshold;

public final class TieredPlanVersionThresholds {
    private TieredPlanVersionThresholds() {}

    /** Starts a tiered plan version threshold in status proposed. */
    public static TieredPlanVersionThreshold newTieredPlanVersionThreshold(String code, String title) {
        return new TieredPlanVersionThreshold(
                code,
                title,
                0,
                0.0,
                false,
                "",
                "",
                "",
                TieredPlanVersionThresholdStatus.PROPOSED);
    }
}
