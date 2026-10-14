package com.acme.finance.leasing.lease.exception;

/** Where a lease exception is in its life cycle. */
public enum LeaseExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LeaseExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
