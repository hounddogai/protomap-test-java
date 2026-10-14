package com.acme.finance.spendctl.approvalchain.assignment;

/** Where a approval chain assignment is in its life cycle. */
public enum ApprovalChainAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
