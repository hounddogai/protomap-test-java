package com.acme.finance.spendctl.approvalchain.window;

public final class ApprovalChainWindows {
    private ApprovalChainWindows() {}

    /** Starts a approval chain window in status idle. */
    public static ApprovalChainWindow newApprovalChainWindow(String code, String label) {
        return new ApprovalChainWindow(code, label, 0.0, "", 0, 0.0, "", 0, "", 0, ApprovalChainWindowStatus.IDLE);
    }
}
