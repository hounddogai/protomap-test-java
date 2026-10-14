package com.acme.finance.taxops.taxreturn.group;

public final class TaxReturnManifests {
    private TaxReturnManifests() {}

    /** Starts a tax return manifest in status idle. */
    public static TaxReturnManifest newTaxReturnManifest(String code, String name) {
        return new TaxReturnManifest(code, name, 0.0, false, 0, "", 0, "", "", 0.0, 0.0, TaxReturnManifestStatus.IDLE);
    }
}
