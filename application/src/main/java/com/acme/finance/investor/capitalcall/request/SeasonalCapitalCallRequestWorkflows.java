package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalCapitalCallRequestWorkflows {
    private SeasonalCapitalCallRequestWorkflows() {}

    public static SeasonalCapitalCallRequestWorkflow newSeasonalCapitalCallRequestWorkflow(SeasonalCapitalCallRequestStore store, Clock clock) {
        return new SeasonalCapitalCallRequestWorkflow(
                store,
                SeasonalCapitalCallRequestRules.defaultSeasonalCapitalCallRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
