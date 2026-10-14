package com.acme.finance.cashmgmt.sweep.allocation;

public final class CappedSweepBundles {
    private CappedSweepBundles() {}

    /** Starts a capped sweep bundle in status new. */
    public static CappedSweepBundle newCappedSweepBundle(String code, String label) {
        return new CappedSweepBundle(code, label, 0.0, "", 0, 0, "", 0.0, "", "", CappedSweepBundleStatus.NEW);
    }
}
