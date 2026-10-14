package com.acme.finance.spendctl.spendlimit.request;

public final class SpendLimitBundles {
    private SpendLimitBundles() {}

    /** Starts a spend limit bundle in status draft. */
    public static SpendLimitBundle newSpendLimitBundle(String code, String title) {
        return new SpendLimitBundle(code, title, 0.0, "", "", "", "", SpendLimitBundleStatus.DRAFT);
    }
}
