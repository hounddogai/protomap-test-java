package com.acme.finance.taxops.withholding.bundle;

public final class WithholdingBundles {
    private WithholdingBundles() {}

    /** Starts a withholding bundle in status new. */
    public static WithholdingBundle newWithholdingBundle(String code, String name) {
        return new WithholdingBundle(code, name, 0.0, 0.0, 0, WithholdingBundleStatus.NEW);
    }
}
