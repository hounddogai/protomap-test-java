package com.acme.finance.cashmgmt.sweep.target;

public final class GlobalSweepBundles {
    private GlobalSweepBundles() {}

    /** Starts a global sweep bundle in status idle. */
    public static GlobalSweepBundle newGlobalSweepBundle(String code, String title) {
        return new GlobalSweepBundle(code, title, 0.0, 0, false, "", "", "", 0, "", 0, GlobalSweepBundleStatus.IDLE);
    }
}
