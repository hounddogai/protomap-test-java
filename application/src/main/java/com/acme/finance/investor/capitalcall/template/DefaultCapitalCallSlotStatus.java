package com.acme.finance.investor.capitalcall.template;

/** Where a default capital call slot is in its life cycle. */
public enum DefaultCapitalCallSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultCapitalCallSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
