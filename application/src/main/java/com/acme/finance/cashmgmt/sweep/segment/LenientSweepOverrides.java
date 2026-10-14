package com.acme.finance.cashmgmt.sweep.segment;

public final class LenientSweepOverrides {
    private LenientSweepOverrides() {}

    /** Starts a lenient sweep override in status new. */
    public static LenientSweepOverride newLenientSweepOverride(String code, String name) {
        return new LenientSweepOverride(code, name, "", "", 0, LenientSweepOverrideStatus.NEW);
    }
}
