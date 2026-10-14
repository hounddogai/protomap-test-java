package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainMappingRules {
    private ApprovalChainMappingRules() {}

    public static ApprovalChainMappingValidator defaultApprovalChainMappingValidator() {
        return new ApprovalChainMappingValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainMappingQuantityRangeRule(255, 1000),
                        new ApprovalChainMappingRequiredSourceRule("approval chain mapping needs this field"),
                        new ApprovalChainMappingAllowedCodeRule(new ArrayList<>(List.of("tiered", "manual", "weighted"))),
                        new ApprovalChainMappingNameLengthRule(64))));
    }
}
