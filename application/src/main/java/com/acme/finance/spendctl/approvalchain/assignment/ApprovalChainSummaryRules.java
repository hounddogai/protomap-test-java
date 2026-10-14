package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainSummaryRules {
    private ApprovalChainSummaryRules() {}

    public static ApprovalChainSummaryValidator defaultApprovalChainSummaryValidator() {
        return new ApprovalChainSummaryValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainSummaryRequiredCurrencyRule("approval chain summary needs an entry"),
                        new ApprovalChainSummaryRequiredCodeRule("approval chain summary needs an entry"),
                        new ApprovalChainSummaryQuantityRangeRule(16, 64))));
    }
}
