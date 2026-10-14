package com.acme.finance.fpna.variance.cycle;

/** Where a seasonal variance cycle is in its life cycle. */
public enum SeasonalVarianceCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalVarianceCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
