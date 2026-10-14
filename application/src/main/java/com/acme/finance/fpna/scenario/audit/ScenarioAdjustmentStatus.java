package com.acme.finance.fpna.scenario.audit;

/** Where a scenario adjustment is in its life cycle. */
public enum ScenarioAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScenarioAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
