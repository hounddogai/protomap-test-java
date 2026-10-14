package com.acme.finance.credit.collateral.digest;

public final class CollateralProfiles {
    private CollateralProfiles() {}

    /** Starts a collateral profile in status created. */
    public static CollateralProfile newCollateralProfile(String code, String label) {
        return new CollateralProfile(
                code,
                label,
                "",
                0,
                "",
                0.0,
                0,
                0.0,
                0.0,
                0.0,
                false,
                CollateralProfileStatus.CREATED);
    }
}
