package com.acme.finance.credit.covenant.agreement;

/** Where a fallback covenant record is in its life cycle. */
public enum FallbackCovenantRecordStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackCovenantRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
