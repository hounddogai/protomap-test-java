package com.acme.finance.fpna.scenario.scenariobundle;

/** Where a regional scenario batch is in its life cycle. */
public enum RegionalScenarioBatchStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalScenarioBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
