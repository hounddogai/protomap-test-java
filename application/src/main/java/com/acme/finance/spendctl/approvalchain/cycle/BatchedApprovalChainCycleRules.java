package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedApprovalChainCycleRules {
    private BatchedApprovalChainCycleRules() {}

    public static BatchedApprovalChainCycleValidator defaultBatchedApprovalChainCycleValidator() {
        return new BatchedApprovalChainCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedApprovalChainCycleNameLengthRule(16),
                        new BatchedApprovalChainCycleRequiredLedgerCodeRule("batched approval chain cycle needs an entry"),
                        new BatchedApprovalChainCycleSequenceRangeRule(32, 3600),
                        new BatchedApprovalChainCyclePriorityRangeRule(16, 86400),
                        new BatchedApprovalChainCycleRequiredReviewerRule("batched approval chain cycle needs an entry"))));
    }
}
