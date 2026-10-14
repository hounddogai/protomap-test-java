package com.acme.finance.spendctl.approvalchain.chainprofile;

/** Where a seasonal approval chain plan is in its life cycle. */
public enum SeasonalApprovalChainPlanStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalApprovalChainPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
