package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainDigestRules {
    private ApprovalChainDigestRules() {}

    public static ApprovalChainDigestValidator defaultApprovalChainDigestValidator() {
        return new ApprovalChainDigestValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainDigestAllowedCategoryRule(
                                new ArrayList<>(List.of("weighted", "scheduled", "scheduled"))),
                        new ApprovalChainDigestCodeLengthRule(86400),
                        new ApprovalChainDigestBudgetRangeRule(2.2, 556.7),
                        new ApprovalChainDigestRequiredCodeRule("approval chain digest needs this field"),
                        new ApprovalChainDigestRequiredLabelRule("approval chain digest needs a value"),
                        new ApprovalChainDigestUpdatedAtRangeRule(32, 32))));
    }
}
