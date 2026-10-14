package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainPlanRules {
    private ApprovalChainPlanRules() {}

    public static ApprovalChainPlanValidator defaultApprovalChainPlanValidator() {
        return new ApprovalChainPlanValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainPlanRequiredCodeRule("approval chain plan needs this field"),
                        new ApprovalChainPlanCodeLengthRule(86400),
                        new ApprovalChainPlanRequiredReviewerRule("approval chain plan needs an entry"))));
    }
}
