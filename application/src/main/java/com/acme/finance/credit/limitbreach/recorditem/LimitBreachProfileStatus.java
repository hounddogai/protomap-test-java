package com.acme.finance.credit.limitbreach.recorditem;

/** Where a limit breach profile is in its life cycle. */
public enum LimitBreachProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
