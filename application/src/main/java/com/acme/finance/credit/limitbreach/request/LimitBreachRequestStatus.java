package com.acme.finance.credit.limitbreach.request;

/** Where a limit breach request is in its life cycle. */
public enum LimitBreachRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
