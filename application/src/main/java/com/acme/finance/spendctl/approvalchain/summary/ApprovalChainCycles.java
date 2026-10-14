package com.acme.finance.spendctl.approvalchain.summary;

public final class ApprovalChainCycles {
    private ApprovalChainCycles() {}

    /** Starts a approval chain cycle in status draft. */
    public static ApprovalChainCycle newApprovalChainCycle(String code, String label) {
        return new ApprovalChainCycle(code, label, false, "", 0.0, 0, 0, 0, ApprovalChainCycleStatus.DRAFT);
    }
}
