package com.acme.finance.taxops.withholding.withholdingbundle;

public final class CappedWithholdingBundles {
    private CappedWithholdingBundles() {}

    /** Starts a capped withholding bundle in status open. */
    public static CappedWithholdingBundle newCappedWithholdingBundle(String code, String label) {
        return new CappedWithholdingBundle(code, label, 0, 0, false, 0.0, "", "", CappedWithholdingBundleStatus.OPEN);
    }
}
