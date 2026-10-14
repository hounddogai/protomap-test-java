package com.acme.finance.cashmgmt.cashposition.quota;

public final class CashPositionLedgers {
    private CashPositionLedgers() {}

    /** Starts a cash position ledger in status draft. */
    public static CashPositionLedger newCashPositionLedger(String code, String title) {
        return new CashPositionLedger(code, title, 0, "", "", CashPositionLedgerStatus.DRAFT);
    }
}
