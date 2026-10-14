package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachMetricWorkflows {
    private LimitBreachMetricWorkflows() {}

    public static LimitBreachMetricManager newLimitBreachMetricManager(LimitBreachMetricStore store, Clock clock) {
        return new LimitBreachMetricManager(
                store,
                LimitBreachMetricRules.defaultLimitBreachMetricValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachMetricEngines.defaultLimitBreachMetricEngine());
    }
}
