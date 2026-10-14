package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitForecastWorkflows {
    private SpendLimitForecastWorkflows() {}

    public static SpendLimitForecastDesk newSpendLimitForecastDesk(SpendLimitForecastStore store, Clock clock, Registry flags) {
        return new SpendLimitForecastDesk(
                store,
                SpendLimitForecastRules.defaultSpendLimitForecastValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitForecastEngines.defaultSpendLimitForecastEngine(flags));
    }
}
