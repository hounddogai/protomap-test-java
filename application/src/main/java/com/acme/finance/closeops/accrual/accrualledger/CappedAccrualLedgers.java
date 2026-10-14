package com.acme.finance.closeops.accrual.accrualledger;

public final class CappedAccrualLedgers {
    private CappedAccrualLedgers() {}

    /** Starts a capped accrual ledger in status draft. */
    public static CappedAccrualLedger newCappedAccrualLedger(String code, String label) {
        return new CappedAccrualLedger(code, label, "", 0, 0, "", 0, "", "", CappedAccrualLedgerStatus.DRAFT);
    }
}
