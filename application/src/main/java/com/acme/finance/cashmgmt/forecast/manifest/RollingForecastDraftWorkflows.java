package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingForecastDraftWorkflows {
    private RollingForecastDraftWorkflows() {}

    public static RollingForecastDraftDesk newRollingForecastDraftDesk(RollingForecastDraftStore store, Clock clock) {
        return new RollingForecastDraftDesk(
                store,
                RollingForecastDraftRules.defaultRollingForecastDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
