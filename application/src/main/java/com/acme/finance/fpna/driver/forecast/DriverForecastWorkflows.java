package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverForecastWorkflows {
    private DriverForecastWorkflows() {}

    public static DriverForecastWorkflow newDriverForecastWorkflow(DriverForecastStore store, Clock clock) {
        return new DriverForecastWorkflow(
                store,
                DriverForecastRules.defaultDriverForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
