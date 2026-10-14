package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryApprovalChainAssignmentWorkflows {
    private PrimaryApprovalChainAssignmentWorkflows() {}

    public static PrimaryApprovalChainAssignmentDesk newPrimaryApprovalChainAssignmentDesk(PrimaryApprovalChainAssignmentStore store, Clock clock) {
        return new PrimaryApprovalChainAssignmentDesk(
                store,
                PrimaryApprovalChainAssignmentRules.defaultPrimaryApprovalChainAssignmentValidator(),
                clock,
                new ArrayList<>(),
                PrimaryApprovalChainAssignmentEngines.defaultPrimaryApprovalChainAssignmentEngine());
    }
}
