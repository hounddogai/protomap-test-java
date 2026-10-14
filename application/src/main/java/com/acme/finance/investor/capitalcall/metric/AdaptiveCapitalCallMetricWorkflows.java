package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveCapitalCallMetricWorkflows {
    private AdaptiveCapitalCallMetricWorkflows() {}

    public static AdaptiveCapitalCallMetricService newAdaptiveCapitalCallMetricService(AdaptiveCapitalCallMetricStore store, Clock clock) {
        return new AdaptiveCapitalCallMetricService(
                store,
                AdaptiveCapitalCallMetricRules.defaultAdaptiveCapitalCallMetricValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveCapitalCallMetricEngines.defaultAdaptiveCapitalCallMetricEngine());
    }
}
