package com.acme.finance.fpna.scenario.schedule;

/** Where a scenario metric is in its life cycle. */
public enum ScenarioMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScenarioMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
