package com.acme.finance.cashmgmt.cashposition.positiondraft;

public final class RegionalCashPositionBundles {
    private RegionalCashPositionBundles() {}

    /** Starts a regional cash position bundle in status open. */
    public static RegionalCashPositionBundle newRegionalCashPositionBundle(String code, String name) {
        return new RegionalCashPositionBundle(
                code,
                name,
                "",
                0.0,
                0,
                "",
                "",
                0.0,
                RegionalCashPositionBundleStatus.OPEN);
    }
}
