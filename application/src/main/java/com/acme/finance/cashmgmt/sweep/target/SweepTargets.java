package com.acme.finance.cashmgmt.sweep.target;

public final class SweepTargets {
    private SweepTargets() {}

    /** Starts a sweep target in status created. */
    public static SweepTarget newSweepTarget(String code, String label) {
        return new SweepTarget(code, label, "", "", 0.0, SweepTargetStatus.CREATED);
    }
}
