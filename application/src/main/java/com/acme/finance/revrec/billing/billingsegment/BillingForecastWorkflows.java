package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingForecastWorkflows {
    private BillingForecastWorkflows() {}

    public static BillingForecastService newBillingForecastService(BillingForecastStore store, Clock clock) {
        return new BillingForecastService(
                store,
                BillingForecastRules.defaultBillingForecastValidator(),
                clock,
                new ArrayList<>(),
                BillingForecastEngines.defaultBillingForecastEngine());
    }
}
