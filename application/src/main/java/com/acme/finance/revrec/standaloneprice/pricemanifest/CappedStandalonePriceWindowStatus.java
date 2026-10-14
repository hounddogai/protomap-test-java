package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** Where a capped standalone price window is in its life cycle. */
public enum CappedStandalonePriceWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedStandalonePriceWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
