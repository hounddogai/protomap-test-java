package com.acme.finance.spendctl.approvalchain.profile;

public final class ApprovalChainThresholds {
    private ApprovalChainThresholds() {}

    /** Starts a approval chain threshold in status idle. */
    public static ApprovalChainThreshold newApprovalChainThreshold(String code, String label) {
        return new ApprovalChainThreshold(code, label, 0, false, false, "", "", ApprovalChainThresholdStatus.IDLE);
    }
}
