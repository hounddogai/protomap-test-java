package com.acme.finance.closeops.accrual.accrualledger;

/** Where a capped accrual ledger is in its life cycle. */
public enum CappedAccrualLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedAccrualLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
