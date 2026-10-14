package com.acme.finance.fpna.planversion.policy;

public final class TieredPlanVersionOverrides {
    private TieredPlanVersionOverrides() {}

    /** Starts a tiered plan version override in status new. */
    public static TieredPlanVersionOverride newTieredPlanVersionOverride(String code, String title) {
        return new TieredPlanVersionOverride(
                code,
                title,
                "",
                "",
                false,
                false,
                0.0,
                TieredPlanVersionOverrideStatus.NEW);
    }
}
