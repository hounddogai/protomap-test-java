package com.acme.finance.cashmgmt.cashposition.overrideitem;

public final class CashPositionOverrides {
    private CashPositionOverrides() {}

    /** Starts a cash position override in status new. */
    public static CashPositionOverride newCashPositionOverride(String code, String title) {
        return new CashPositionOverride(code, title, 0, 0, 0, 0.0, "", CashPositionOverrideStatus.NEW);
    }
}
