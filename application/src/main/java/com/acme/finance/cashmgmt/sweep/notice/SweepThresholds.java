package com.acme.finance.cashmgmt.sweep.notice;

public final class SweepThresholds {
    private SweepThresholds() {}

    /** Starts a sweep threshold in status created. */
    public static SweepThreshold newSweepThreshold(String code, String name) {
        return new SweepThreshold(code, name, 0.0, "", 0, false, 0, 0, SweepThresholdStatus.CREATED);
    }
}
