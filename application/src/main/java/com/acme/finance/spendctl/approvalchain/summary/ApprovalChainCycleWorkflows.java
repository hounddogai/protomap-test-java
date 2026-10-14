package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainCycleWorkflows {
    private ApprovalChainCycleWorkflows() {}

    public static ApprovalChainCycleService newApprovalChainCycleService(ApprovalChainCycleStore store, Clock clock) {
        return new ApprovalChainCycleService(
                store,
                ApprovalChainCycleRules.defaultApprovalChainCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
