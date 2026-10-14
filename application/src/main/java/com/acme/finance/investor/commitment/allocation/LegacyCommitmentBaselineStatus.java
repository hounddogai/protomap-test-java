package com.acme.finance.investor.commitment.allocation;

/** Where a legacy commitment baseline is in its life cycle. */
public enum LegacyCommitmentBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyCommitmentBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
