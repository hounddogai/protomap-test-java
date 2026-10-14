package com.acme.finance.cashmgmt.cashposition.target;

public final class CashPositionManifests {
    private CashPositionManifests() {}

    /** Starts a cash position manifest in status created. */
    public static CashPositionManifest newCashPositionManifest(String code, String name) {
        return new CashPositionManifest(code, name, "", "", 0.0, 0, CashPositionManifestStatus.CREATED);
    }
}
