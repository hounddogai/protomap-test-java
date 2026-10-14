package com.acme.finance.revrec.standaloneprice.draft;

/** Where a rolling standalone price group is in its life cycle. */
public enum RollingStandalonePriceGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingStandalonePriceGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
