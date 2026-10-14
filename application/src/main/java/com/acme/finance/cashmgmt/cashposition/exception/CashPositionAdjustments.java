package com.acme.finance.cashmgmt.cashposition.exception;

public final class CashPositionAdjustments {
    private CashPositionAdjustments() {}

    /** Starts a cash position adjustment in status open. */
    public static CashPositionAdjustment newCashPositionAdjustment(String code, String label) {
        return new CashPositionAdjustment(
                code,
                label,
                0,
                0.0,
                0,
                0.0,
                0,
                "",
                0.0,
                "",
                0.0,
                CashPositionAdjustmentStatus.OPEN);
    }
}
