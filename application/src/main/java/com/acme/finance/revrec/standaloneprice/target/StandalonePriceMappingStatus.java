package com.acme.finance.revrec.standaloneprice.target;

/** Where a standalone price mapping is in its life cycle. */
public enum StandalonePriceMappingStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StandalonePriceMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
