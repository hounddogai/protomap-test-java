package com.acme.finance.spendctl.approvalchain.recorditem;

/** Where a adaptive approval chain assignment is in its life cycle. */
public enum AdaptiveApprovalChainAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveApprovalChainAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
