package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainAdjustmentRules {
    private ApprovalChainAdjustmentRules() {}

    public static ApprovalChainAdjustmentValidator defaultApprovalChainAdjustmentValidator() {
        return new ApprovalChainAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainAdjustmentFxRateRangeRule(3.0, 1085.0),
                        new ApprovalChainAdjustmentRevisionRangeRule(32, 32),
                        new ApprovalChainAdjustmentCodeLengthRule(80),
                        new ApprovalChainAdjustmentExternalRefLengthRule(3600),
                        new ApprovalChainAdjustmentCostCenterLengthRule(64))));
    }
}
