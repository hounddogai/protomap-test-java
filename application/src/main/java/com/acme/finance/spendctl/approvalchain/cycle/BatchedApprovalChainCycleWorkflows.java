package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedApprovalChainCycleWorkflows {
    private BatchedApprovalChainCycleWorkflows() {}

    public static BatchedApprovalChainCycleWorkflow newBatchedApprovalChainCycleWorkflow(BatchedApprovalChainCycleStore store, Clock clock) {
        return new BatchedApprovalChainCycleWorkflow(
                store,
                BatchedApprovalChainCycleRules.defaultBatchedApprovalChainCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
