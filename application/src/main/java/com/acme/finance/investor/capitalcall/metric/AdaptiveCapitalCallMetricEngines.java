package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCapitalCallMetricEngines {
    private AdaptiveCapitalCallMetricEngines() {}

    public static AdaptiveCapitalCallMetricEngine defaultAdaptiveCapitalCallMetricEngine() {
        return new AdaptiveCapitalCallMetricEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveCapitalCallMetricAdjuster(7872.0),
                        new TieredAdaptiveCapitalCallMetricAdjuster(
                                new ArrayList<>(List.of(3288.0, 4677.0, 4695.0)),
                                new ArrayList<>(List.of(0.97, 1.15, 1.06))),
                        new MinimumAdaptiveCapitalCallMetricAdjuster(8.1))),
                new ArrayList<>(),
                4.0,
                40094.2);
    }
}
