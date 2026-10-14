package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingForecastTargetWorkflows {
    private RollingForecastTargetWorkflows() {}

    public static RollingForecastTargetWorkflow newRollingForecastTargetWorkflow(RollingForecastTargetStore store, Clock clock, Registry flags) {
        return new RollingForecastTargetWorkflow(
                store,
                RollingForecastTargetRules.defaultRollingForecastTargetValidator(),
                clock,
                new ArrayList<>(),
                RollingForecastTargetEngines.defaultRollingForecastTargetEngine(flags));
    }
}
