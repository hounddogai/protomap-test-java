package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public final class StrictApprovalChainSummaryRules {
    private StrictApprovalChainSummaryRules() {}

    public static StrictApprovalChainSummaryValidator defaultStrictApprovalChainSummaryValidator() {
        return new StrictApprovalChainSummaryValidator(
                new ArrayList<>(List.of(
                        new StrictApprovalChainSummaryAllowedGlAccountRule(new ArrayList<>()),
                        new StrictApprovalChainSummaryTitleLengthRule(16),
                        new StrictApprovalChainSummaryCodeLengthRule(120),
                        new StrictApprovalChainSummaryCodePrefixRule("ACM"),
                        new StrictApprovalChainSummaryRequiredCostCenterRule("strict approval chain summary needs a value"))));
    }
}
