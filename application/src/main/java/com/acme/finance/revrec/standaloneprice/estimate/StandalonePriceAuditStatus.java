package com.acme.finance.revrec.standaloneprice.estimate;

/** Where a standalone price audit is in its life cycle. */
public enum StandalonePriceAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
