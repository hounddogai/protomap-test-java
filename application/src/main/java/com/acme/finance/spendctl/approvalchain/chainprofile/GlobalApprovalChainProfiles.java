package com.acme.finance.spendctl.approvalchain.chainprofile;

public final class GlobalApprovalChainProfiles {
    private GlobalApprovalChainProfiles() {}

    /** Starts a global approval chain profile in status draft. */
    public static GlobalApprovalChainProfile newGlobalApprovalChainProfile(String code, String title) {
        return new GlobalApprovalChainProfile(code, title, 0, 0.0, 0.0, GlobalApprovalChainProfileStatus.DRAFT);
    }
}
