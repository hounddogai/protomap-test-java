package com.acme.finance.closeops.elimination.segment;

public final class EliminationBundles {
    private EliminationBundles() {}

    /** Starts a elimination bundle in status open. */
    public static EliminationBundle newEliminationBundle(String code, String title) {
        return new EliminationBundle(code, title, 0.0, 0.0, "", 0.0, 0.0, "", "", EliminationBundleStatus.OPEN);
    }
}
