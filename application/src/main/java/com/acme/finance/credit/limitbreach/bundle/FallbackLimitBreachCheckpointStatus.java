package com.acme.finance.credit.limitbreach.bundle;

/** Where a fallback limit breach checkpoint is in its life cycle. */
public enum FallbackLimitBreachCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackLimitBreachCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
