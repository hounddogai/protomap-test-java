package com.acme.finance.revrec.schedule.metric;

/** Where a batched schedule ledger is in its life cycle. */
public enum BatchedScheduleLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedScheduleLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
