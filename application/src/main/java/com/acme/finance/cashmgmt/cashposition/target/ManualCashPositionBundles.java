package com.acme.finance.cashmgmt.cashposition.target;

public final class ManualCashPositionBundles {
    private ManualCashPositionBundles() {}

    /** Starts a manual cash position bundle in status created. */
    public static ManualCashPositionBundle newManualCashPositionBundle(String code, String name) {
        return new ManualCashPositionBundle(code, name, 0, 0.0, 0, 0, "", 0.0, ManualCashPositionBundleStatus.CREATED);
    }
}
