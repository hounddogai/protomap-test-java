package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainEstimateRules {
    private ApprovalChainEstimateRules() {}

    public static ApprovalChainEstimateValidator defaultApprovalChainEstimateValidator() {
        return new ApprovalChainEstimateValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainEstimateTitleLengthRule(32),
                        new ApprovalChainEstimateEntityCodeLengthRule(16),
                        new ApprovalChainEstimateCostRangeRule(1.0, 2984.4))));
    }
}
