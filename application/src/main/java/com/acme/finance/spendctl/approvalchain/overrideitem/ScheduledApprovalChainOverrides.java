package com.acme.finance.spendctl.approvalchain.overrideitem;

public final class ScheduledApprovalChainOverrides {
    private ScheduledApprovalChainOverrides() {}

    /** Starts a scheduled approval chain override in status new. */
    public static ScheduledApprovalChainOverride newScheduledApprovalChainOverride(String code, String label) {
        return new ScheduledApprovalChainOverride(code, label, false, 0, 0, ScheduledApprovalChainOverrideStatus.NEW);
    }
}
