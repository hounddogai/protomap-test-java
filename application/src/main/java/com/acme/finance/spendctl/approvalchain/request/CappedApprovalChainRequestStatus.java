package com.acme.finance.spendctl.approvalchain.request;

/** Where a capped approval chain request is in its life cycle. */
public enum CappedApprovalChainRequestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedApprovalChainRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
