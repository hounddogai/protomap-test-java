package com.acme.finance.fpna.scenario.slot;

/** Where a weighted scenario plan is in its life cycle. */
public enum WeightedScenarioPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedScenarioPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
