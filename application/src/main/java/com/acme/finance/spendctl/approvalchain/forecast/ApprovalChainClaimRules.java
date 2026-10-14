package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainClaimRules {
    private ApprovalChainClaimRules() {}

    public static ApprovalChainClaimValidator defaultApprovalChainClaimValidator() {
        return new ApprovalChainClaimValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainClaimActiveGuardRule(80),
                        new ApprovalChainClaimQuantityRangeRule(32, 86400),
                        new ApprovalChainClaimSummaryLengthRule(255),
                        new ApprovalChainClaimLabelLengthRule(3600),
                        new ApprovalChainClaimRequiredSummaryRule("approval chain claim needs this field"),
                        new ApprovalChainClaimRequiredLabelRule("approval chain claim needs an entry"))));
    }
}
