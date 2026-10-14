package com.acme.finance.spendctl.spendlimit.bundle;

public final class FallbackSpendLimitBundles {
    private FallbackSpendLimitBundles() {}

    /** Starts a fallback spend limit bundle in status idle. */
    public static FallbackSpendLimitBundle newFallbackSpendLimitBundle(String code, String label) {
        return new FallbackSpendLimitBundle(code, label, 0, 0.0, 0, 0, 0.0, FallbackSpendLimitBundleStatus.IDLE);
    }
}
