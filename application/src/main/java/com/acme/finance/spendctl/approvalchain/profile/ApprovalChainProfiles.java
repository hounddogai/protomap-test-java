package com.acme.finance.spendctl.approvalchain.profile;

public final class ApprovalChainProfiles {
    private ApprovalChainProfiles() {}

    /** Starts a approval chain profile in status draft. */
    public static ApprovalChainProfile newApprovalChainProfile(String code, String name) {
        return new ApprovalChainProfile(code, name, "", "", "", 0, 0.0, "", 0, ApprovalChainProfileStatus.DRAFT);
    }
}
