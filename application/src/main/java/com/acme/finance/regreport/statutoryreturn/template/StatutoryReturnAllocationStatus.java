package com.acme.finance.regreport.statutoryreturn.template;

/** Where a statutory return allocation is in its life cycle. */
public enum StatutoryReturnAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StatutoryReturnAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
