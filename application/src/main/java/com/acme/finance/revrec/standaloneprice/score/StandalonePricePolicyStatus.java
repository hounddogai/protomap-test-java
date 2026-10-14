package com.acme.finance.revrec.standaloneprice.score;

/** Where a standalone price policy is in its life cycle. */
public enum StandalonePricePolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StandalonePricePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
