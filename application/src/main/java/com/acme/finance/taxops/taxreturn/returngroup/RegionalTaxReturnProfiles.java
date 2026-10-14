package com.acme.finance.taxops.taxreturn.returngroup;

public final class RegionalTaxReturnProfiles {
    private RegionalTaxReturnProfiles() {}

    /** Starts a regional tax return profile in status new. */
    public static RegionalTaxReturnProfile newRegionalTaxReturnProfile(String code, String title) {
        return new RegionalTaxReturnProfile(
                code,
                title,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                "",
                0,
                RegionalTaxReturnProfileStatus.NEW);
    }
}
