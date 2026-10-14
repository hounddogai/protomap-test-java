package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public final class GlobalApprovalChainAdjustmentRules {
    private GlobalApprovalChainAdjustmentRules() {}

    public static GlobalApprovalChainAdjustmentValidator defaultGlobalApprovalChainAdjustmentValidator() {
        return new GlobalApprovalChainAdjustmentValidator(
                new ArrayList<>(List.of(
                        new GlobalApprovalChainAdjustmentAllowedCodeRule(new ArrayList<>(List.of("global"))),
                        new GlobalApprovalChainAdjustmentRequiredCodeRule("global approval chain adjustment needs this field"),
                        new GlobalApprovalChainAdjustmentCodePrefixRule("Q"),
                        new GlobalApprovalChainAdjustmentRequiredLocaleRule("global approval chain adjustment needs this field"),
                        new GlobalApprovalChainAdjustmentLocaleLengthRule(64),
                        new GlobalApprovalChainAdjustmentAmountRangeRule(6.8, 4514.5))));
    }
}
