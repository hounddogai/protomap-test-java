package com.acme.finance.leasing.lease.rollup;

/** Where a pending lease proposal is in its life cycle. */
public enum PendingLeaseProposalStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingLeaseProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
