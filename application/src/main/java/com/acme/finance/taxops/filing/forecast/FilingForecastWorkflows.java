package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingForecastWorkflows {
    private FilingForecastWorkflows() {}

    public static FilingForecastManager newFilingForecastManager(FilingForecastStore store, Clock clock) {
        return new FilingForecastManager(
                store,
                FilingForecastRules.defaultFilingForecastValidator(),
                clock,
                new ArrayList<>(),
                FilingForecastEngines.defaultFilingForecastEngine());
    }
}
