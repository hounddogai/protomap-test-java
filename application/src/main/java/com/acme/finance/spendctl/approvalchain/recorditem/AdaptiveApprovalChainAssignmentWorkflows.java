package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveApprovalChainAssignmentWorkflows {
    private AdaptiveApprovalChainAssignmentWorkflows() {}

    public static AdaptiveApprovalChainAssignmentDesk newAdaptiveApprovalChainAssignmentDesk(AdaptiveApprovalChainAssignmentStore store, Clock clock, Registry flags) {
        return new AdaptiveApprovalChainAssignmentDesk(
                store,
                AdaptiveApprovalChainAssignmentRules.defaultAdaptiveApprovalChainAssignmentValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveApprovalChainAssignmentEngines.defaultAdaptiveApprovalChainAssignmentEngine(flags));
    }
}
