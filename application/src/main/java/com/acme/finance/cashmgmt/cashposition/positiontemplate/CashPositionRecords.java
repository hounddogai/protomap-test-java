package com.acme.finance.cashmgmt.cashposition.positiontemplate;

public final class CashPositionRecords {
    private CashPositionRecords() {}

    /** Starts a cash position record in status draft. */
    public static CashPositionRecord newCashPositionRecord(String code, String name) {
        return new CashPositionRecord(code, name, 0.0, 0.0, "", 0, "", CashPositionRecordStatus.DRAFT);
    }
}
