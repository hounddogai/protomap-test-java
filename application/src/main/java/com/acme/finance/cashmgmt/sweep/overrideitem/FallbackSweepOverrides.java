package com.acme.finance.cashmgmt.sweep.overrideitem;

public final class FallbackSweepOverrides {
    private FallbackSweepOverrides() {}

    /** Starts a fallback sweep override in status draft. */
    public static FallbackSweepOverride newFallbackSweepOverride(String code, String name) {
        return new FallbackSweepOverride(code, name, false, 0.0, "", 0, FallbackSweepOverrideStatus.DRAFT);
    }
}
