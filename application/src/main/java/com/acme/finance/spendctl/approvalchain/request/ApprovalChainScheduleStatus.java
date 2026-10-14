package com.acme.finance.spendctl.approvalchain.request;

/** Where a approval chain schedule is in its life cycle. */
public enum ApprovalChainScheduleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ApprovalChainScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
