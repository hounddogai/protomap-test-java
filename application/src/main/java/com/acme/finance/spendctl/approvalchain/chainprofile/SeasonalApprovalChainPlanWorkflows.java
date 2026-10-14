package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalApprovalChainPlanWorkflows {
    private SeasonalApprovalChainPlanWorkflows() {}

    public static SeasonalApprovalChainPlanCoordinator newSeasonalApprovalChainPlanCoordinator(SeasonalApprovalChainPlanStore store, Clock clock, Registry flags) {
        return new SeasonalApprovalChainPlanCoordinator(
                store,
                SeasonalApprovalChainPlanRules.defaultSeasonalApprovalChainPlanValidator(),
                clock,
                new ArrayList<>(),
                SeasonalApprovalChainPlanEngines.defaultSeasonalApprovalChainPlanEngine(flags));
    }
}
