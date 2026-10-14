package com.acme.finance.spendctl.approvalchain.summary;

/** Where a approval chain draft is in its life cycle. */
public enum ApprovalChainDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ApprovalChainDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
