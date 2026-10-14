package com.acme.finance.fpna.scenario.draft;

/** Where a batched scenario window is in its life cycle. */
public enum BatchedScenarioWindowStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedScenarioWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
