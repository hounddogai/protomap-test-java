package com.acme.finance.spendctl.approvalchain.checkpoint;

/** Where a approval chain checkpoint is in its life cycle. */
public enum ApprovalChainCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ApprovalChainCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
