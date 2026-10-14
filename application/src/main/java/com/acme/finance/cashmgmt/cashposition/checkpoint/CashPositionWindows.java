package com.acme.finance.cashmgmt.cashposition.checkpoint;

public final class CashPositionWindows {
    private CashPositionWindows() {}

    /** Starts a cash position window in status planned. */
    public static CashPositionWindow newCashPositionWindow(String code, String name) {
        return new CashPositionWindow(code, name, 0, 0, 0, CashPositionWindowStatus.PLANNED);
    }
}
