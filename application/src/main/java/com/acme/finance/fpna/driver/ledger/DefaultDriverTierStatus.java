package com.acme.finance.fpna.driver.ledger;

/** Where a default driver tier is in its life cycle. */
public enum DefaultDriverTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultDriverTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
