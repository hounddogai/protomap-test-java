package com.acme.finance.revrec.contract.bundle;

public final class LenientContractBundles {
    private LenientContractBundles() {}

    /** Starts a lenient contract bundle in status created. */
    public static LenientContractBundle newLenientContractBundle(String code, String label) {
        return new LenientContractBundle(code, label, 0.0, "", "", LenientContractBundleStatus.CREATED);
    }
}
