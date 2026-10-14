package com.acme.finance.revrec.standaloneprice.quota;

/** Where a standalone price quota is in its life cycle. */
public enum StandalonePriceQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StandalonePriceQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
