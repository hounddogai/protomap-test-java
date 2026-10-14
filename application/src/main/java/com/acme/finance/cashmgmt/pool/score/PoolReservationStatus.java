package com.acme.finance.cashmgmt.pool.score;

/** Where a pool reservation is in its life cycle. */
public enum PoolReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PoolReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
