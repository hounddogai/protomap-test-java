package com.acme.finance.cashmgmt.cashposition.rule;

public final class CashPositionBundles {
    private CashPositionBundles() {}

    /** Starts a cash position bundle in status created. */
    public static CashPositionBundle newCashPositionBundle(String code, String name) {
        return new CashPositionBundle(code, name, 0.0, 0.0, 0.0, 0, CashPositionBundleStatus.CREATED);
    }
}
