package com.acme.finance.spendctl.approvalchain.summary;

public final class GlobalApprovalChainAdjustments {
    private GlobalApprovalChainAdjustments() {}

    /** Starts a global approval chain adjustment in status idle. */
    public static GlobalApprovalChainAdjustment newGlobalApprovalChainAdjustment(String code, String name) {
        return new GlobalApprovalChainAdjustment(code, name, 0.0, "", 0.0, GlobalApprovalChainAdjustmentStatus.IDLE);
    }
}
