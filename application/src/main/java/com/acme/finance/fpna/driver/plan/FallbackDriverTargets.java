package com.acme.finance.fpna.driver.plan;

public final class FallbackDriverTargets {
    private FallbackDriverTargets() {}

    /** Starts a fallback driver target in status new. */
    public static FallbackDriverTarget newFallbackDriverTarget(String code, String name) {
        return new FallbackDriverTarget(
                code,
                name,
                0.0,
                0,
                0.0,
                0,
                0.0,
                false,
                "",
                false,
                0.0,
                FallbackDriverTargetStatus.NEW);
    }
}
