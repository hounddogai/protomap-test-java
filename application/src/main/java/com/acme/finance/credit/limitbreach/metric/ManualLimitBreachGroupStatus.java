package com.acme.finance.credit.limitbreach.metric;

/** Where a manual limit breach group is in its life cycle. */
public enum ManualLimitBreachGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualLimitBreachGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
