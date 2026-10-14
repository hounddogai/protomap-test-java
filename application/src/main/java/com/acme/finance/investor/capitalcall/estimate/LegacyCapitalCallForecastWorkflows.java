package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyCapitalCallForecastWorkflows {
    private LegacyCapitalCallForecastWorkflows() {}

    public static LegacyCapitalCallForecastService newLegacyCapitalCallForecastService(LegacyCapitalCallForecastStore store, Clock clock) {
        return new LegacyCapitalCallForecastService(
                store,
                LegacyCapitalCallForecastRules.defaultLegacyCapitalCallForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
