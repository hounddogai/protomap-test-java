package com.acme.finance.leasing.renewal.renewalpolicy;

public final class RenewalBundles {
    private RenewalBundles() {}

    /** Starts a renewal bundle in status created. */
    public static RenewalBundle newRenewalBundle(String code, String name) {
        return new RenewalBundle(code, name, "", 0.0, false, "", 0, "", RenewalBundleStatus.CREATED);
    }
}
