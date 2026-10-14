package com.acme.finance.taxops.taxlot.bundle;

public final class TaxLotBundles {
    private TaxLotBundles() {}

    /** Starts a tax lot bundle in status proposed. */
    public static TaxLotBundle newTaxLotBundle(String code, String title) {
        return new TaxLotBundle(code, title, false, 0, 0, false, "", 0, "", TaxLotBundleStatus.PROPOSED);
    }
}
