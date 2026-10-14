package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public final class AdaptiveSweepGroups {
    private AdaptiveSweepGroups() {}

    /** Starts a adaptive sweep group in status created. */
    public static AdaptiveSweepGroup newAdaptiveSweepGroup(String code, String label) {
        return new AdaptiveSweepGroup(code, label, 0, "", 0, "", 0, AdaptiveSweepGroupStatus.CREATED);
    }
}
