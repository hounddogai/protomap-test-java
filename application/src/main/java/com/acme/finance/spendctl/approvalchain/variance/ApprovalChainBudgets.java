package com.acme.finance.spendctl.approvalchain.variance;

public final class ApprovalChainBudgets {
    private ApprovalChainBudgets() {}

    /** Starts a approval chain budget in status requested. */
    public static ApprovalChainBudget newApprovalChainBudget(String code, String title) {
        return new ApprovalChainBudget(code, title, 0.0, 0.0, 0.0, 0, false, 0, ApprovalChainBudgetStatus.REQUESTED);
    }
}
