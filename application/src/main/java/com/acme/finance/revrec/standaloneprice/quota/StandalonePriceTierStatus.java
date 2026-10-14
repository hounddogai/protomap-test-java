package com.acme.finance.revrec.standaloneprice.quota;

/** Where a standalone price tier is in its life cycle. */
public enum StandalonePriceTierStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StandalonePriceTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
