package com.acme.finance.fpna.scenario.template;

/** Where a scenario digest is in its life cycle. */
public enum ScenarioDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScenarioDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
