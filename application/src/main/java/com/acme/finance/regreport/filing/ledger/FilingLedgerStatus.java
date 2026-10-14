package com.acme.finance.regreport.filing.ledger;

/** Where a filing ledger is in its life cycle. */
public enum FilingLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FilingLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
