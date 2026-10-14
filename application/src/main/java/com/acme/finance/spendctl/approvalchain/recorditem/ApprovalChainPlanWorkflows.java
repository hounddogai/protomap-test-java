package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainPlanWorkflows {
    private ApprovalChainPlanWorkflows() {}

    public static ApprovalChainPlanManager newApprovalChainPlanManager(ApprovalChainPlanStore store, Clock clock) {
        return new ApprovalChainPlanManager(
                store,
                ApprovalChainPlanRules.defaultApprovalChainPlanValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainPlanEngines.defaultApprovalChainPlanEngine());
    }
}
