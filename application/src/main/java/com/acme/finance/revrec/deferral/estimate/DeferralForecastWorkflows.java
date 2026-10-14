package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralForecastWorkflows {
    private DeferralForecastWorkflows() {}

    public static DeferralForecastDesk newDeferralForecastDesk(DeferralForecastStore store, Clock clock, Registry flags) {
        return new DeferralForecastDesk(
                store,
                DeferralForecastRules.defaultDeferralForecastValidator(),
                clock,
                new ArrayList<>(),
                DeferralForecastEngines.defaultDeferralForecastEngine(flags));
    }
}
