package com.acme.finance.credit.limitbreach.checkpoint;

/** Where a pending limit breach checkpoint is in its life cycle. */
public enum PendingLimitBreachCheckpointStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingLimitBreachCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
