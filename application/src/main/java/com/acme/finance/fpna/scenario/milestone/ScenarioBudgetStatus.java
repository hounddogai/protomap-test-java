package com.acme.finance.fpna.scenario.milestone;

/** Where a scenario budget is in its life cycle. */
public enum ScenarioBudgetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScenarioBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
