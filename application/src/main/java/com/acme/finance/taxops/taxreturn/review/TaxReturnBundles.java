package com.acme.finance.taxops.taxreturn.review;

public final class TaxReturnBundles {
    private TaxReturnBundles() {}

    /** Starts a tax return bundle in status idle. */
    public static TaxReturnBundle newTaxReturnBundle(String code, String label) {
        return new TaxReturnBundle(code, label, 0, 0, false, TaxReturnBundleStatus.IDLE);
    }
}
