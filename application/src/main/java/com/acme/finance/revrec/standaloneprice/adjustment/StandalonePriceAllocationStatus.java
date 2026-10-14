package com.acme.finance.revrec.standaloneprice.adjustment;

/** Where a standalone price allocation is in its life cycle. */
public enum StandalonePriceAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StandalonePriceAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
