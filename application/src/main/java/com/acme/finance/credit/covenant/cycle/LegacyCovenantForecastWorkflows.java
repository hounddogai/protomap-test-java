package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyCovenantForecastWorkflows {
    private LegacyCovenantForecastWorkflows() {}

    public static LegacyCovenantForecastWorkflow newLegacyCovenantForecastWorkflow(LegacyCovenantForecastStore store, Clock clock, Registry flags) {
        return new LegacyCovenantForecastWorkflow(
                store,
                LegacyCovenantForecastRules.defaultLegacyCovenantForecastValidator(),
                clock,
                new ArrayList<>(),
                LegacyCovenantForecastEngines.defaultLegacyCovenantForecastEngine(flags));
    }
}
