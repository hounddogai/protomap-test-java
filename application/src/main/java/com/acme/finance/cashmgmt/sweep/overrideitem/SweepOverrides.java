package com.acme.finance.cashmgmt.sweep.overrideitem;

public final class SweepOverrides {
    private SweepOverrides() {}

    /** Starts a sweep override in status new. */
    public static SweepOverride newSweepOverride(String code, String title) {
        return new SweepOverride(code, title, "", 0.0, 0.0, SweepOverrideStatus.NEW);
    }
}
