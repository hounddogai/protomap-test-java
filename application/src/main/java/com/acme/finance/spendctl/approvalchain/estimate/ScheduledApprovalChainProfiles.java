package com.acme.finance.spendctl.approvalchain.estimate;

public final class ScheduledApprovalChainProfiles {
    private ScheduledApprovalChainProfiles() {}

    /** Starts a scheduled approval chain profile in status idle. */
    public static ScheduledApprovalChainProfile newScheduledApprovalChainProfile(String code, String label) {
        return new ScheduledApprovalChainProfile(
                code,
                label,
                "",
                0.0,
                "",
                0.0,
                "",
                "",
                0,
                0,
                0,
                ScheduledApprovalChainProfileStatus.IDLE);
    }
}
