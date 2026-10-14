package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ForecastOverrideWorkflows {
    private ForecastOverrideWorkflows() {}

    public static ForecastOverrideDesk newForecastOverrideDesk(ForecastOverrideStore store, Clock clock, Registry flags) {
        return new ForecastOverrideDesk(
                store,
                ForecastOverrideRules.defaultForecastOverrideValidator(),
                clock,
                new ArrayList<>(),
                ForecastOverrideEngines.defaultForecastOverrideEngine(flags));
    }
}
