package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalFilingForecastWorkflows {
    private GlobalFilingForecastWorkflows() {}

    public static GlobalFilingForecastWorkflow newGlobalFilingForecastWorkflow(GlobalFilingForecastStore store, Clock clock) {
        return new GlobalFilingForecastWorkflow(
                store,
                GlobalFilingForecastRules.defaultGlobalFilingForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
