package com.acme.finance.cashmgmt.pool.budget;

/** Where a tiered pool agreement is in its life cycle. */
public enum TieredPoolAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TieredPoolAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
