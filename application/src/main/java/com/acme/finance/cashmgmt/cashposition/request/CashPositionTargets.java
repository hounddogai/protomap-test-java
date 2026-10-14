package com.acme.finance.cashmgmt.cashposition.request;

public final class CashPositionTargets {
    private CashPositionTargets() {}

    /** Starts a cash position target in status new. */
    public static CashPositionTarget newCashPositionTarget(String code, String name) {
        return new CashPositionTarget(code, name, "", 0, 0, "", 0.0, "", "", 0, CashPositionTargetStatus.NEW);
    }
}
