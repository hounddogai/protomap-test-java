package com.acme.finance.investor.capitalcall.agreement;

/** Where a capital call window is in its life cycle. */
public enum CapitalCallWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CapitalCallWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
