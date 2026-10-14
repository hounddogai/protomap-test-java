package com.acme.finance.spendctl.approvalchain.assignment;

/** Where a approval chain notice is in its life cycle. */
public enum ApprovalChainNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
