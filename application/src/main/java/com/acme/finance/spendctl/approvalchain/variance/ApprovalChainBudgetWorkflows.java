package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainBudgetWorkflows {
    private ApprovalChainBudgetWorkflows() {}

    public static ApprovalChainBudgetService newApprovalChainBudgetService(ApprovalChainBudgetStore store, Clock clock) {
        return new ApprovalChainBudgetService(
                store,
                ApprovalChainBudgetRules.defaultApprovalChainBudgetValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainBudgetEngines.defaultApprovalChainBudgetEngine());
    }
}
