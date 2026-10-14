package com.acme.finance.spendctl.approvalchain.chainprofile;

public final class DefaultApprovalChainProfiles {
    private DefaultApprovalChainProfiles() {}

    /** Starts a default approval chain profile in status created. */
    public static DefaultApprovalChainProfile newDefaultApprovalChainProfile(String code, String label) {
        return new DefaultApprovalChainProfile(
                code,
                label,
                "",
                "",
                0.0,
                0,
                "",
                "",
                0,
                0,
                0,
                DefaultApprovalChainProfileStatus.CREATED);
    }
}
