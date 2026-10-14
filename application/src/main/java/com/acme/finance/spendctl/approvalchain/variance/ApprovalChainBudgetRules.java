package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainBudgetRules {
    private ApprovalChainBudgetRules() {}

    public static ApprovalChainBudgetValidator defaultApprovalChainBudgetValidator() {
        return new ApprovalChainBudgetValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainBudgetCodeLengthRule(1000),
                        new ApprovalChainBudgetAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new ApprovalChainBudgetDiscountRangeRule(7.2, 2933.1),
                        new ApprovalChainBudgetRequiredCodeRule("approval chain budget needs an entry"),
                        new ApprovalChainBudgetRequiredTitleRule("approval chain budget needs an entry"))));
    }
}
