package com.acme.finance.fpna.scenario.scenariotemplate;

/** Where a global scenario variance is in its life cycle. */
public enum GlobalScenarioVarianceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalScenarioVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
