package com.acme.finance.fpna.scenario.draft;

/** Where a weighted scenario cycle is in its life cycle. */
public enum WeightedScenarioCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedScenarioCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
