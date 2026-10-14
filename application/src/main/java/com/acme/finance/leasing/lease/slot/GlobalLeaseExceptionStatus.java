package com.acme.finance.leasing.lease.slot;

/** Where a global lease exception is in its life cycle. */
public enum GlobalLeaseExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalLeaseExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
