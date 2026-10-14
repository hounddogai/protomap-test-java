package com.acme.finance.credit.collateral.assignment;

public final class CollateralManifests {
    private CollateralManifests() {}

    /** Starts a collateral manifest in status requested. */
    public static CollateralManifest newCollateralManifest(String code, String label) {
        return new CollateralManifest(
                code,
                label,
                0,
                0.0,
                "",
                0,
                "",
                0.0,
                0.0,
                "",
                0,
                CollateralManifestStatus.REQUESTED);
    }
}
