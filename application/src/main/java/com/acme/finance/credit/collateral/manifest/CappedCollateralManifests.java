package com.acme.finance.credit.collateral.manifest;

public final class CappedCollateralManifests {
    private CappedCollateralManifests() {}

    /** Starts a capped collateral manifest in status planned. */
    public static CappedCollateralManifest newCappedCollateralManifest(String code, String label) {
        return new CappedCollateralManifest(
                code,
                label,
                false,
                0,
                "",
                "",
                0.0,
                0,
                CappedCollateralManifestStatus.PLANNED);
    }
}
