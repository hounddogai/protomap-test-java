package com.acme.finance.spendctl.approvalchain.profile;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainThresholdRules {
    private ApprovalChainThresholdRules() {}

    public static ApprovalChainThresholdValidator defaultApprovalChainThresholdValidator() {
        return new ApprovalChainThresholdValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainThresholdAllowedSummaryRule(new ArrayList<>()),
                        new ApprovalChainThresholdFiscalPeriodLengthRule(120),
                        new ApprovalChainThresholdCodeLengthRule(255),
                        new ApprovalChainThresholdRequiredCodeRule("approval chain threshold needs this field"))));
    }
}
