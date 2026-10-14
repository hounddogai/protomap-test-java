package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainCycleRules {
    private ApprovalChainCycleRules() {}

    public static ApprovalChainCycleValidator defaultApprovalChainCycleValidator() {
        return new ApprovalChainCycleValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainCycleStartsAtRangeRule(1000, 86400),
                        new ApprovalChainCycleAllowedLabelRule(new ArrayList<>()),
                        new ApprovalChainCycleLabelLengthRule(120),
                        new ApprovalChainCycleRequiredCodeRule("approval chain cycle needs this field"),
                        new ApprovalChainCycleCodePrefixRule("REF"),
                        new ApprovalChainCycleRequiredUnitRule("approval chain cycle needs a value"))));
    }
}
