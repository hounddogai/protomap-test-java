package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastProposalWorkflows {
    private ForecastProposalWorkflows() {}

    public static ForecastProposalCoordinator newForecastProposalCoordinator(ForecastProposalStore store, Clock clock) {
        return new ForecastProposalCoordinator(
                store,
                ForecastProposalRules.defaultForecastProposalValidator(),
                clock,
                new ArrayList<>(),
                ForecastProposalEngines.defaultForecastProposalEngine());
    }
}
