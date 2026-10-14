package com.acme.finance.revrec.standaloneprice.draft;

/** Where a batched standalone price preference is in its life cycle. */
public enum BatchedStandalonePricePreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedStandalonePricePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
