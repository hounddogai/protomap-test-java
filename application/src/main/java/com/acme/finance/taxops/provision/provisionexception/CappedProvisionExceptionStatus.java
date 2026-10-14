package com.acme.finance.taxops.provision.provisionexception;

/** Where a capped provision exception is in its life cycle. */
public enum CappedProvisionExceptionStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedProvisionExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
