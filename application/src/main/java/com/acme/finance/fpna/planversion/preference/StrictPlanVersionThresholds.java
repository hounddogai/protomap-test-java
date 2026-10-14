package com.acme.finance.fpna.planversion.preference;

public final class StrictPlanVersionThresholds {
    private StrictPlanVersionThresholds() {}

    /** Starts a strict plan version threshold in status requested. */
    public static StrictPlanVersionThreshold newStrictPlanVersionThreshold(String code, String label) {
        return new StrictPlanVersionThreshold(
                code,
                label,
                "",
                false,
                0,
                "",
                StrictPlanVersionThresholdStatus.REQUESTED);
    }
}
