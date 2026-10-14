package com.acme.finance.investor.nav.navcheckpoint;

/** Where a nav mapping is in its life cycle. */
public enum NavMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    NavMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
