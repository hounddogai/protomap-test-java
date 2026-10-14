package com.acme.finance.fpna.planversion.versionrollup;

public final class GlobalPlanVersionThresholds {
    private GlobalPlanVersionThresholds() {}

    /** Starts a global plan version threshold in status open. */
    public static GlobalPlanVersionThreshold newGlobalPlanVersionThreshold(String code, String title) {
        return new GlobalPlanVersionThreshold(
                code,
                title,
                0,
                0,
                0.0,
                "",
                0,
                0.0,
                GlobalPlanVersionThresholdStatus.OPEN);
    }
}
