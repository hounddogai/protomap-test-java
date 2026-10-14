package com.acme.finance.regreport.filing.ledger;

public final class FilingLedgers {
    private FilingLedgers() {}

    /** Starts a filing ledger in status idle. */
    public static FilingLedger newFilingLedger(String code, String title) {
        return new FilingLedger(code, title, 0, "", "", "", 0, 0, 0.0, FilingLedgerStatus.IDLE);
    }
}
