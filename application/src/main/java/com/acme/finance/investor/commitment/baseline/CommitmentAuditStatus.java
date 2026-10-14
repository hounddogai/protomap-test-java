package com.acme.finance.investor.commitment.baseline;

/** Where a commitment audit is in its life cycle. */
public enum CommitmentAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CommitmentAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
