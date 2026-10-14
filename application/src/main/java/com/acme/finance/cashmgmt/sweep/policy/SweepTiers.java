package com.acme.finance.cashmgmt.sweep.policy;

public final class SweepTiers {
    private SweepTiers() {}

    /** Starts a sweep tier in status open. */
    public static SweepTier newSweepTier(String code, String label) {
        return new SweepTier(code, label, 0.0, 0.0, 0.0, "", SweepTierStatus.OPEN);
    }
}
