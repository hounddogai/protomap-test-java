package com.acme.finance.spendctl.spendlimit.limitpreference;

/** Where a spend limit threshold is in its life cycle. */
public enum SpendLimitThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SpendLimitThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
