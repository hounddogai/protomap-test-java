package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainTierWorkflows {
    private ApprovalChainTierWorkflows() {}

    public static ApprovalChainTierCoordinator newApprovalChainTierCoordinator(ApprovalChainTierStore store, Clock clock) {
        return new ApprovalChainTierCoordinator(
                store,
                ApprovalChainTierRules.defaultApprovalChainTierValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainTierEngines.defaultApprovalChainTierEngine());
    }
}
