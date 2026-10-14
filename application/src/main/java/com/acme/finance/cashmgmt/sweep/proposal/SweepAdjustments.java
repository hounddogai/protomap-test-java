package com.acme.finance.cashmgmt.sweep.proposal;

public final class SweepAdjustments {
    private SweepAdjustments() {}

    /** Starts a sweep adjustment in status proposed. */
    public static SweepAdjustment newSweepAdjustment(String code, String label) {
        return new SweepAdjustment(code, label, 0.0, 0.0, "", 0.0, 0, "", 0.0, SweepAdjustmentStatus.PROPOSED);
    }
}
