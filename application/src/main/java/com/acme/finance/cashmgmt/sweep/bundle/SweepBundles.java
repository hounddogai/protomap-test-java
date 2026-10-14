package com.acme.finance.cashmgmt.sweep.bundle;

public final class SweepBundles {
    private SweepBundles() {}

    /** Starts a sweep bundle in status open. */
    public static SweepBundle newSweepBundle(String code, String label) {
        return new SweepBundle(code, label, 0, 0, false, "", 0, 0, SweepBundleStatus.OPEN);
    }
}
