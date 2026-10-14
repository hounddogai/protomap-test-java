package com.acme.finance.cashmgmt.sweep.proposal;

/** Where a strict sweep proposal is in its life cycle. */
public enum StrictSweepProposalStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictSweepProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
