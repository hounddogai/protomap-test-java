package com.acme.finance.spendctl.approvalchain.window;

public final class AdaptiveApprovalChainBudgets {
    private AdaptiveApprovalChainBudgets() {}

    /** Starts a adaptive approval chain budget in status open. */
    public static AdaptiveApprovalChainBudget newAdaptiveApprovalChainBudget(String code, String title) {
        return new AdaptiveApprovalChainBudget(
                code,
                title,
                0,
                0,
                "",
                0.0,
                "",
                0.0,
                AdaptiveApprovalChainBudgetStatus.OPEN);
    }
}
