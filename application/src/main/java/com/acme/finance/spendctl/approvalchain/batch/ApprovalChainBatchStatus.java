package com.acme.finance.spendctl.approvalchain.batch;

/** Where a approval chain batch is in its life cycle. */
public enum ApprovalChainBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
