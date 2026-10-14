package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainPolicyRules {
    private ApprovalChainPolicyRules() {}

    public static ApprovalChainPolicyValidator defaultApprovalChainPolicyValidator() {
        return new ApprovalChainPolicyValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainPolicyRequiredCodeRule("approval chain policy needs this field"),
                        new ApprovalChainPolicyCodePrefixRule("X"),
                        new ApprovalChainPolicyRequiredSummaryRule("approval chain policy needs a value"),
                        new ApprovalChainPolicyAllowedExternalRefRule(new ArrayList<>()),
                        new ApprovalChainPolicyFxRateRangeRule(0.1, 3105.1))));
    }
}
