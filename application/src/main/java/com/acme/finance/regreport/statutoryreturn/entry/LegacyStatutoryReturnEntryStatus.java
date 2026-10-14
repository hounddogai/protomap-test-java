package com.acme.finance.regreport.statutoryreturn.entry;

/** Where a legacy statutory return entry is in its life cycle. */
public enum LegacyStatutoryReturnEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyStatutoryReturnEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
