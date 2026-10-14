package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalForecastWorkflows {
    private RenewalForecastWorkflows() {}

    public static RenewalForecastCoordinator newRenewalForecastCoordinator(RenewalForecastStore store, Clock clock) {
        return new RenewalForecastCoordinator(
                store,
                RenewalForecastRules.defaultRenewalForecastValidator(),
                clock,
                new ArrayList<>(),
                RenewalForecastEngines.defaultRenewalForecastEngine());
    }
}
