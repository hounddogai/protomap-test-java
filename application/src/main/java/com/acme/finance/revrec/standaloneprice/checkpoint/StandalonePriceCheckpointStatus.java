package com.acme.finance.revrec.standaloneprice.checkpoint;

/** Where a standalone price checkpoint is in its life cycle. */
public enum StandalonePriceCheckpointStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StandalonePriceCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
