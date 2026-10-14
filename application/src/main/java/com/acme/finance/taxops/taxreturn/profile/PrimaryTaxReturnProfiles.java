package com.acme.finance.taxops.taxreturn.profile;

public final class PrimaryTaxReturnProfiles {
    private PrimaryTaxReturnProfiles() {}

    /** Starts a primary tax return profile in status proposed. */
    public static PrimaryTaxReturnProfile newPrimaryTaxReturnProfile(String code, String title) {
        return new PrimaryTaxReturnProfile(
                code,
                title,
                0.0,
                "",
                0.0,
                0.0,
                "",
                0,
                "",
                false,
                PrimaryTaxReturnProfileStatus.PROPOSED);
    }
}
