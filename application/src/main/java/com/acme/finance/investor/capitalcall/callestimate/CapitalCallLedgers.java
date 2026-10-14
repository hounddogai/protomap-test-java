package com.acme.finance.investor.capitalcall.callestimate;

public final class CapitalCallLedgers {
    private CapitalCallLedgers() {}

    /** Starts a capital call ledger in status created. */
    public static CapitalCallLedger newCapitalCallLedger(String code, String name) {
        return new CapitalCallLedger(code, name, "", 0.0, 0.0, 0.0, CapitalCallLedgerStatus.CREATED);
    }
}
