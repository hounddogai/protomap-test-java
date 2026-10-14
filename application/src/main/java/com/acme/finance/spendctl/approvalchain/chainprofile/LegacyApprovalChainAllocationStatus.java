package com.acme.finance.spendctl.approvalchain.chainprofile;

/** Where a legacy approval chain allocation is in its life cycle. */
public enum LegacyApprovalChainAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyApprovalChainAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
