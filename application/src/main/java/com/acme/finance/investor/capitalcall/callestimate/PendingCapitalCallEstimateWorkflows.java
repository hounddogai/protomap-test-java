package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingCapitalCallEstimateWorkflows {
    private PendingCapitalCallEstimateWorkflows() {}

    public static PendingCapitalCallEstimateCoordinator newPendingCapitalCallEstimateCoordinator(PendingCapitalCallEstimateStore store, Clock clock) {
        return new PendingCapitalCallEstimateCoordinator(
                store,
                PendingCapitalCallEstimateRules.defaultPendingCapitalCallEstimateValidator(),
                clock,
                new ArrayList<>(),
                PendingCapitalCallEstimateEngines.defaultPendingCapitalCallEstimateEngine());
    }
}
