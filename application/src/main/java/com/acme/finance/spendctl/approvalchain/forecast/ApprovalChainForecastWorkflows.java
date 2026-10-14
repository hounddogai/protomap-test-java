package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainForecastWorkflows {
    private ApprovalChainForecastWorkflows() {}

    public static ApprovalChainForecastCoordinator newApprovalChainForecastCoordinator(ApprovalChainForecastStore store, Clock clock) {
        return new ApprovalChainForecastCoordinator(
                store,
                ApprovalChainForecastRules.defaultApprovalChainForecastValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainForecastEngines.defaultApprovalChainForecastEngine());
    }
}
