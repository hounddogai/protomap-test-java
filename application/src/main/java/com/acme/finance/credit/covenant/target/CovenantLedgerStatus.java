package com.acme.finance.credit.covenant.target;

/** Where a covenant ledger is in its life cycle. */
public enum CovenantLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CovenantLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
