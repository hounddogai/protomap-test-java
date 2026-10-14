package com.acme.finance.regreport.statutoryreturn.notice;

/** Where a statutory return entry is in its life cycle. */
public enum StatutoryReturnEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StatutoryReturnEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
