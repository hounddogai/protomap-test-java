package com.acme.finance.investor.commitment.cycle;

/** Where a seasonal commitment cycle is in its life cycle. */
public enum SeasonalCommitmentCycleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalCommitmentCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
