package com.acme.finance.fpna.scenario.forecast;

/** Where a scenario forecast is in its life cycle. */
public enum ScenarioForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScenarioForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
