package com.acme.finance.revrec.standaloneprice.estimate;

/** Where a default standalone price proposal is in its life cycle. */
public enum DefaultStandalonePriceProposalStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultStandalonePriceProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
