package com.acme.finance.fpna.scenario.rollup;

/** Where a seasonal scenario rollup is in its life cycle. */
public enum SeasonalScenarioRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalScenarioRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
