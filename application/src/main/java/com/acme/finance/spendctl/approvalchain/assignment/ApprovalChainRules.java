package com.acme.finance.spendctl.approvalchain.assignment;

public final class ApprovalChainRules {
    private ApprovalChainRules() {}

    /** Starts a approval chain rule in status draft. */
    public static ApprovalChainRule newApprovalChainRule(String code, String title) {
        return new ApprovalChainRule(code, title, 0.0, 0, 0.0, 0, 0.0, false, 0, 0.0, ApprovalChainRuleStatus.DRAFT);
    }
}
