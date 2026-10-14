package com.acme.finance.spendctl.approvalchain.summary;

/** Where a approval chain cycle is in its life cycle. */
public enum ApprovalChainCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
