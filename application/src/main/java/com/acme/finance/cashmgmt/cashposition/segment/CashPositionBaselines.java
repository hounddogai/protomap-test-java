package com.acme.finance.cashmgmt.cashposition.segment;

public final class CashPositionBaselines {
    private CashPositionBaselines() {}

    /** Starts a cash position baseline in status draft. */
    public static CashPositionBaseline newCashPositionBaseline(String code, String name) {
        return new CashPositionBaseline(code, name, 0.0, 0, "", "", CashPositionBaselineStatus.DRAFT);
    }
}
