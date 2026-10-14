package com.acme.finance.spendctl.approvalchain.chainassignment;

public final class ApprovalChainOverrides {
    private ApprovalChainOverrides() {}

    /** Starts a approval chain override in status new. */
    public static ApprovalChainOverride newApprovalChainOverride(String code, String name) {
        return new ApprovalChainOverride(code, name, 0.0, false, "", 0, 0, ApprovalChainOverrideStatus.NEW);
    }
}
