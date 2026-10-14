package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainRuleRules {
    private ApprovalChainRuleRules() {}

    public static ApprovalChainRuleValidator defaultApprovalChainRuleValidator() {
        return new ApprovalChainRuleValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainRuleRequiredCodeRule("approval chain rule needs a value"),
                        new ApprovalChainRuleVersionRangeRule(120, 1000),
                        new ApprovalChainRuleCodeLengthRule(32),
                        new ApprovalChainRuleCeilingRangeRule(4.8, 1617.0),
                        new ApprovalChainRuleAllowedCodeRule(new ArrayList<>()))));
    }
}
