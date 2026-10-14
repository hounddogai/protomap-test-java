package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ExposureForecastWorkflows {
    private ExposureForecastWorkflows() {}

    public static ExposureForecastCoordinator newExposureForecastCoordinator(ExposureForecastStore store, Clock clock, Registry flags) {
        return new ExposureForecastCoordinator(
                store,
                ExposureForecastRules.defaultExposureForecastValidator(),
                clock,
                new ArrayList<>(),
                ExposureForecastEngines.defaultExposureForecastEngine(flags));
    }
}
