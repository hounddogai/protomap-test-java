package com.acme.finance.closeops.accrual.ledger;

public final class AccrualLedgers {
    private AccrualLedgers() {}

    /** Starts a accrual ledger in status idle. */
    public static AccrualLedger newAccrualLedger(String code, String title) {
        return new AccrualLedger(code, title, 0, false, 0.0, "", false, 0, 0, 0.0, AccrualLedgerStatus.IDLE);
    }
}
