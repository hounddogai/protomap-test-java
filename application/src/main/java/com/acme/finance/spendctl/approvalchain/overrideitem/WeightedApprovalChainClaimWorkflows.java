package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedApprovalChainClaimWorkflows {
    private WeightedApprovalChainClaimWorkflows() {}

    public static WeightedApprovalChainClaimCoordinator newWeightedApprovalChainClaimCoordinator(WeightedApprovalChainClaimStore store, Clock clock, Registry flags) {
        return new WeightedApprovalChainClaimCoordinator(
                store,
                WeightedApprovalChainClaimRules.defaultWeightedApprovalChainClaimValidator(),
                clock,
                new ArrayList<>(),
                WeightedApprovalChainClaimEngines.defaultWeightedApprovalChainClaimEngine(flags));
    }
}
