package com.acme.finance.regreport.filing.manualfilingcheckpoint;

/** Where a strict filing checkpoint is in its life cycle. */
public enum StrictFilingCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictFilingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
