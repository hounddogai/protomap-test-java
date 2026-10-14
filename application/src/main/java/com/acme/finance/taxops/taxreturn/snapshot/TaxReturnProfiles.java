package com.acme.finance.taxops.taxreturn.snapshot;

public final class TaxReturnProfiles {
    private TaxReturnProfiles() {}

    /** Starts a tax return profile in status idle. */
    public static TaxReturnProfile newTaxReturnProfile(String code, String name) {
        return new TaxReturnProfile(code, name, 0.0, "", "", TaxReturnProfileStatus.IDLE);
    }
}
