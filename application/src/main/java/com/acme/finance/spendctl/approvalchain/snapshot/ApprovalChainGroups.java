package com.acme.finance.spendctl.approvalchain.snapshot;

public final class ApprovalChainGroups {
    private ApprovalChainGroups() {}

    /** Starts a approval chain group in status new. */
    public static ApprovalChainGroup newApprovalChainGroup(String code, String title) {
        return new ApprovalChainGroup(code, title, 0, 0, "", 0.0, "", "", ApprovalChainGroupStatus.NEW);
    }
}
