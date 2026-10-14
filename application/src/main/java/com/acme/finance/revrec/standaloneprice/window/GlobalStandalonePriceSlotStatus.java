package com.acme.finance.revrec.standaloneprice.window;

/** Where a global standalone price slot is in its life cycle. */
public enum GlobalStandalonePriceSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalStandalonePriceSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
