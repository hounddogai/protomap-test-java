package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainBatchRules {
    private ApprovalChainBatchRules() {}

    public static ApprovalChainBatchValidator defaultApprovalChainBatchValidator() {
        return new ApprovalChainBatchValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainBatchRequiredCodeRule("approval chain batch needs this field"),
                        new ApprovalChainBatchCodePrefixRule("OPS"),
                        new ApprovalChainBatchRequiredCostCenterRule("approval chain batch needs this field"),
                        new ApprovalChainBatchBatchSizeRangeRule(120, 86400))));
    }
}
