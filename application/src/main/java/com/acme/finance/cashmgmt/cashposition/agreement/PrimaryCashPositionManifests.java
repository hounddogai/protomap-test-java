package com.acme.finance.cashmgmt.cashposition.agreement;

public final class PrimaryCashPositionManifests {
    private PrimaryCashPositionManifests() {}

    /** Starts a primary cash position manifest in status draft. */
    public static PrimaryCashPositionManifest newPrimaryCashPositionManifest(String code, String name) {
        return new PrimaryCashPositionManifest(code, name, 0, 0, 0.0, 0.0, PrimaryCashPositionManifestStatus.DRAFT);
    }
}
