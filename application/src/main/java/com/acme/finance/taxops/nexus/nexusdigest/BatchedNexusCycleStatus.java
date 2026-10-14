package com.acme.finance.taxops.nexus.nexusdigest;

/** Where a batched nexus cycle is in its life cycle. */
public enum BatchedNexusCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedNexusCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
