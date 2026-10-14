package com.acme.finance.spendctl.approvalchain.recorditem;

public final class ApprovalChainPlans {
    private ApprovalChainPlans() {}

    /** Starts a approval chain plan in status draft. */
    public static ApprovalChainPlan newApprovalChainPlan(String code, String title) {
        return new ApprovalChainPlan(code, title, 0, "", "", 0, "", "", 0, ApprovalChainPlanStatus.DRAFT);
    }
}
