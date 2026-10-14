package com.acme.finance.fpna.scenario.scenariotemplate;

/** Where a scenario review is in its life cycle. */
public enum ScenarioReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScenarioReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
