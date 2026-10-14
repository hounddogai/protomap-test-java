package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveApprovalChainThresholdRules {
    private AdaptiveApprovalChainThresholdRules() {}

    public static AdaptiveApprovalChainThresholdValidator defaultAdaptiveApprovalChainThresholdValidator() {
        return new AdaptiveApprovalChainThresholdValidator(
                new ArrayList<>(List.of(
                        new AdaptiveApprovalChainThresholdApprovalLimitRangeRule(6.1, 4091.1),
                        new AdaptiveApprovalChainThresholdTimezoneLengthRule(1000),
                        new AdaptiveApprovalChainThresholdNameLengthRule(86400),
                        new AdaptiveApprovalChainThresholdBudgetRangeRule(7.7, 3600.3))));
    }
}
