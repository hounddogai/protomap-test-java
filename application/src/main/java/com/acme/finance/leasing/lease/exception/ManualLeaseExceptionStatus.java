package com.acme.finance.leasing.lease.exception;

/** Where a manual lease exception is in its life cycle. */
public enum ManualLeaseExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualLeaseExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
