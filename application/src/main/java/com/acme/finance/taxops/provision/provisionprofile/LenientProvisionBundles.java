package com.acme.finance.taxops.provision.provisionprofile;

public final class LenientProvisionBundles {
    private LenientProvisionBundles() {}

    /** Starts a lenient provision bundle in status requested. */
    public static LenientProvisionBundle newLenientProvisionBundle(String code, String name) {
        return new LenientProvisionBundle(code, name, 0.0, "", 0.0, LenientProvisionBundleStatus.REQUESTED);
    }
}
