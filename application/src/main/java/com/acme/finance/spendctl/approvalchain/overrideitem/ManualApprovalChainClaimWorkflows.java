package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualApprovalChainClaimWorkflows {
    private ManualApprovalChainClaimWorkflows() {}

    public static ManualApprovalChainClaimManager newManualApprovalChainClaimManager(ManualApprovalChainClaimStore store, Clock clock, Registry flags) {
        return new ManualApprovalChainClaimManager(
                store,
                ManualApprovalChainClaimRules.defaultManualApprovalChainClaimValidator(),
                clock,
                new ArrayList<>(),
                ManualApprovalChainClaimEngines.defaultManualApprovalChainClaimEngine(flags));
    }
}
