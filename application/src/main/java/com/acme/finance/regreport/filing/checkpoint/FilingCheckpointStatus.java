package com.acme.finance.regreport.filing.checkpoint;

/** Where a filing checkpoint is in its life cycle. */
public enum FilingCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FilingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
