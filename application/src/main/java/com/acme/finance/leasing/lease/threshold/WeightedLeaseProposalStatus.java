package com.acme.finance.leasing.lease.threshold;

/** Where a weighted lease proposal is in its life cycle. */
public enum WeightedLeaseProposalStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedLeaseProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
