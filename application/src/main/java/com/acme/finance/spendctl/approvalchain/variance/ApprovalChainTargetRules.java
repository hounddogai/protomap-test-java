package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainTargetRules {
    private ApprovalChainTargetRules() {}

    public static ApprovalChainTargetValidator defaultApprovalChainTargetValidator() {
        return new ApprovalChainTargetValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainTargetNameLengthRule(120),
                        new ApprovalChainTargetCodePrefixRule("ACM"),
                        new ApprovalChainTargetRequiredTimezoneRule("approval chain target needs an entry"),
                        new ApprovalChainTargetEndsAtRangeRule(120, 3600),
                        new ApprovalChainTargetRequiredCodeRule("approval chain target needs a value"))));
    }
}
