package com.acme.finance.cashmgmt.sweep.slot;

public final class SweepVariances {
    private SweepVariances() {}

    /** Starts a sweep variance in status open. */
    public static SweepVariance newSweepVariance(String code, String name) {
        return new SweepVariance(code, name, "", 0, 0.0, "", "", 0.0, SweepVarianceStatus.OPEN);
    }
}
