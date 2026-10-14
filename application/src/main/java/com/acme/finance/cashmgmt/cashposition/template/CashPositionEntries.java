package com.acme.finance.cashmgmt.cashposition.template;

public final class CashPositionEntries {
    private CashPositionEntries() {}

    /** Starts a cash position entry in status requested. */
    public static CashPositionEntry newCashPositionEntry(String code, String label) {
        return new CashPositionEntry(code, label, "", "", "", 0.0, CashPositionEntryStatus.REQUESTED);
    }
}
