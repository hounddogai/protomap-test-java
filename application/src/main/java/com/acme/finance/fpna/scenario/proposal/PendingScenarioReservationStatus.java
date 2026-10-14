package com.acme.finance.fpna.scenario.proposal;

/** Where a pending scenario reservation is in its life cycle. */
public enum PendingScenarioReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingScenarioReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
