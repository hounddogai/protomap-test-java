package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public final class BatchedApprovalChainOverrideRules {
    private BatchedApprovalChainOverrideRules() {}

    public static BatchedApprovalChainOverrideValidator defaultBatchedApprovalChainOverrideValidator() {
        return new BatchedApprovalChainOverrideValidator(
                new ArrayList<>(List.of(
                        new BatchedApprovalChainOverrideCapacityRangeRule(16, 255),
                        new BatchedApprovalChainOverrideRequiredCodeRule("batched approval chain override needs a value"),
                        new BatchedApprovalChainOverrideCodeLengthRule(16),
                        new BatchedApprovalChainOverrideWindowDaysRangeRule(16, 1000))));
    }
}
