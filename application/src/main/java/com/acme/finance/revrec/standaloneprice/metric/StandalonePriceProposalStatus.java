package com.acme.finance.revrec.standaloneprice.metric;

/** Where a standalone price proposal is in its life cycle. */
public enum StandalonePriceProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StandalonePriceProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
