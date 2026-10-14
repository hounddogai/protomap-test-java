package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceForecastWorkflows {
    private VarianceForecastWorkflows() {}

    public static VarianceForecastCoordinator newVarianceForecastCoordinator(VarianceForecastStore store, Clock clock, Registry flags) {
        return new VarianceForecastCoordinator(
                store,
                VarianceForecastRules.defaultVarianceForecastValidator(),
                clock,
                new ArrayList<>(),
                VarianceForecastEngines.defaultVarianceForecastEngine(flags));
    }
}
