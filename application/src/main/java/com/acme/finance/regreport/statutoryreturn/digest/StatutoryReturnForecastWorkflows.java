package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnForecastWorkflows {
    private StatutoryReturnForecastWorkflows() {}

    public static StatutoryReturnForecastDesk newStatutoryReturnForecastDesk(StatutoryReturnForecastStore store, Clock clock) {
        return new StatutoryReturnForecastDesk(
                store,
                StatutoryReturnForecastRules.defaultStatutoryReturnForecastValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnForecastEngines.defaultStatutoryReturnForecastEngine());
    }
}
