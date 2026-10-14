package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachMetricEngines {
    private LimitBreachMetricEngines() {}

    public static LimitBreachMetricEngine defaultLimitBreachMetricEngine() {
        return new LimitBreachMetricEngine(
                new ArrayList<>(List.of(
                        new CapLimitBreachMetricAdjuster(25414.0),
                        new SourceLimitBreachMetricAdjuster(new HashMap<>(Map.of("north", 1.25, "central", 0.88))),
                        new PercentLimitBreachMetricAdjuster(-0.1))),
                new ArrayList<>(),
                1.6,
                3102.6);
    }
}
