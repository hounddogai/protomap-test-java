package com.acme.finance.closeops.accrual.ledger;

/** Where a accrual ledger is in its life cycle. */
public enum AccrualLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AccrualLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
