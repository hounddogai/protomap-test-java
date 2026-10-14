package com.acme.finance.spendctl.approvalchain.variance;

public final class ApprovalChainTargets {
    private ApprovalChainTargets() {}

    /** Starts a approval chain target in status requested. */
    public static ApprovalChainTarget newApprovalChainTarget(String code, String name) {
        return new ApprovalChainTarget(code, name, "", 0, "", 0, 0, 0, 0.0, ApprovalChainTargetStatus.REQUESTED);
    }
}
