package com.acme.finance.spendctl.approvalchain.variance;

/** Where a approval chain target is in its life cycle. */
public enum ApprovalChainTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
