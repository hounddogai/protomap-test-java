package com.acme.finance.investor.fund.ledger;

public final class FundLedgers {
    private FundLedgers() {}

    /** Starts a fund ledger in status idle. */
    public static FundLedger newFundLedger(String code, String name) {
        return new FundLedger(code, name, "", 0, "", "", FundLedgerStatus.IDLE);
    }
}
