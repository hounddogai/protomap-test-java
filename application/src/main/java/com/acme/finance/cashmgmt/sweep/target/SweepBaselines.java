package com.acme.finance.cashmgmt.sweep.target;

public final class SweepBaselines {
    private SweepBaselines() {}

    /** Starts a sweep baseline in status idle. */
    public static SweepBaseline newSweepBaseline(String code, String label) {
        return new SweepBaseline(code, label, 0.0, "", "", "", "", "", "", SweepBaselineStatus.IDLE);
    }
}
