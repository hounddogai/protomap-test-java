package com.acme.finance.cashmgmt.cashposition.positionquota;

public final class TieredCashPositionManifests {
    private TieredCashPositionManifests() {}

    /** Starts a tiered cash position manifest in status planned. */
    public static TieredCashPositionManifest newTieredCashPositionManifest(String code, String label) {
        return new TieredCashPositionManifest(code, label, 0.0, 0, "", TieredCashPositionManifestStatus.PLANNED);
    }
}
