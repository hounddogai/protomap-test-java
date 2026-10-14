package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainTargetWorkflows {
    private ApprovalChainTargetWorkflows() {}

    public static ApprovalChainTargetDesk newApprovalChainTargetDesk(ApprovalChainTargetStore store, Clock clock) {
        return new ApprovalChainTargetDesk(
                store,
                ApprovalChainTargetRules.defaultApprovalChainTargetValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainTargetEngines.defaultApprovalChainTargetEngine());
    }
}
