package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainExceptionRules {
    private ApprovalChainExceptionRules() {}

    public static ApprovalChainExceptionValidator defaultApprovalChainExceptionValidator() {
        return new ApprovalChainExceptionValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainExceptionRatioRangeRule(6.9, 1148.6),
                        new ApprovalChainExceptionTitleLengthRule(64),
                        new ApprovalChainExceptionRequiredRegionRule("approval chain exception needs a value"),
                        new ApprovalChainExceptionRequiredCodeRule("approval chain exception needs an entry"),
                        new ApprovalChainExceptionAllowedRegionRule(new ArrayList<>(List.of("legacy", "fallback"))))));
    }
}
