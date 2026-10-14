package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainAssignmentWorkflows {
    private ApprovalChainAssignmentWorkflows() {}

    public static ApprovalChainAssignmentManager newApprovalChainAssignmentManager(ApprovalChainAssignmentStore store, Clock clock) {
        return new ApprovalChainAssignmentManager(
                store,
                ApprovalChainAssignmentRules.defaultApprovalChainAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
