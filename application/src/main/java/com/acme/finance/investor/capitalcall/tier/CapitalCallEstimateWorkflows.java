package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallEstimateWorkflows {
    private CapitalCallEstimateWorkflows() {}

    public static CapitalCallEstimateWorkflow newCapitalCallEstimateWorkflow(CapitalCallEstimateStore store, Clock clock) {
        return new CapitalCallEstimateWorkflow(
                store,
                CapitalCallEstimateRules.defaultCapitalCallEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
