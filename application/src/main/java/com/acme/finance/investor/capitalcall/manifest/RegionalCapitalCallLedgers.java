package com.acme.finance.investor.capitalcall.manifest;

public final class RegionalCapitalCallLedgers {
    private RegionalCapitalCallLedgers() {}

    /** Starts a regional capital call ledger in status idle. */
    public static RegionalCapitalCallLedger newRegionalCapitalCallLedger(String code, String title) {
        return new RegionalCapitalCallLedger(code, title, "", "", "", 0.0, RegionalCapitalCallLedgerStatus.IDLE);
    }
}
