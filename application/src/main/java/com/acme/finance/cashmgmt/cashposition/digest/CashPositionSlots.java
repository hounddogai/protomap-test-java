package com.acme.finance.cashmgmt.cashposition.digest;

public final class CashPositionSlots {
    private CashPositionSlots() {}

    /** Starts a cash position slot in status proposed. */
    public static CashPositionSlot newCashPositionSlot(String code, String title) {
        return new CashPositionSlot(code, title, 0.0, "", "", 0.0, "", "", 0.0, CashPositionSlotStatus.PROPOSED);
    }
}
