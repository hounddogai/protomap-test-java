package com.acme.finance.fpna.scenario.variance;

/** Where a seasonal scenario snapshot is in its life cycle. */
public enum SeasonalScenarioSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalScenarioSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
