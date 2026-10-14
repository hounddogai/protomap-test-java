package com.acme.finance.revrec.standaloneprice.manifest;

/** Where a capped standalone price claim is in its life cycle. */
public enum CappedStandalonePriceClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedStandalonePriceClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
