package com.acme.finance.revrec.standaloneprice.digest;

/** Where a standalone price digest is in its life cycle. */
public enum StandalonePriceDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StandalonePriceDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
