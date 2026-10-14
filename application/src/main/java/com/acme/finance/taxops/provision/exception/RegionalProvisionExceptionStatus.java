package com.acme.finance.taxops.provision.exception;

/** Where a regional provision exception is in its life cycle. */
public enum RegionalProvisionExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalProvisionExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
