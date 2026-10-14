package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingCashPositionForecastWorkflows {
    private RollingCashPositionForecastWorkflows() {}

    public static RollingCashPositionForecastWorkflow newRollingCashPositionForecastWorkflow(RollingCashPositionForecastStore store, Clock clock, Registry flags) {
        return new RollingCashPositionForecastWorkflow(
                store,
                RollingCashPositionForecastRules.defaultRollingCashPositionForecastValidator(),
                clock,
                new ArrayList<>(),
                RollingCashPositionForecastEngines.defaultRollingCashPositionForecastEngine(flags));
    }
}
