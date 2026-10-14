package com.acme.finance.investor.nav.review;

public final class NavBundles {
    private NavBundles() {}

    /** Starts a nav bundle in status requested. */
    public static NavBundle newNavBundle(String code, String name) {
        return new NavBundle(code, name, "", 0.0, 0.0, 0.0, NavBundleStatus.REQUESTED);
    }
}
