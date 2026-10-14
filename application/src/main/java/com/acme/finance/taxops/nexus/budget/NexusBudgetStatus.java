package com.acme.finance.taxops.nexus.budget;

/** Where a nexus budget is in its life cycle. */
public enum NexusBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    NexusBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
