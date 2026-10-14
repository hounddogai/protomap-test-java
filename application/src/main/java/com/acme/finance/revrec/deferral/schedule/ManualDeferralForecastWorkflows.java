package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualDeferralForecastWorkflows {
    private ManualDeferralForecastWorkflows() {}

    public static ManualDeferralForecastCoordinator newManualDeferralForecastCoordinator(ManualDeferralForecastStore store, Clock clock) {
        return new ManualDeferralForecastCoordinator(
                store,
                ManualDeferralForecastRules.defaultManualDeferralForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
