package com.acme.finance.fpna.allocation.notice;

/** Where a allocation ledger is in its life cycle. */
public enum AllocationLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AllocationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
