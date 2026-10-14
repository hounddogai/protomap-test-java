package com.acme.finance.revrec.schedule.batch;

/** Where a schedule batch is in its life cycle. */
public enum ScheduleBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduleBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
