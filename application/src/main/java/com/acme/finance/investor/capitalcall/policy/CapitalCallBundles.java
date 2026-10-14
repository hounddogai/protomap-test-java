package com.acme.finance.investor.capitalcall.policy;

public final class CapitalCallBundles {
    private CapitalCallBundles() {}

    /** Starts a capital call bundle in status open. */
    public static CapitalCallBundle newCapitalCallBundle(String code, String label) {
        return new CapitalCallBundle(code, label, "", "", "", "", 0.0, 0, CapitalCallBundleStatus.OPEN);
    }
}
