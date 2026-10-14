package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingFilingMetricEngines {
    private RollingFilingMetricEngines() {}

    public static RollingFilingMetricEngine defaultRollingFilingMetricEngine() {
        return new RollingFilingMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingFilingMetricAdjuster(25.7),
                        new TieredRollingFilingMetricAdjuster(
                                new ArrayList<>(List.of(6549.0, 8650.0, 9794.0)),
                                new ArrayList<>(List.of(0.9, 0.93, 1.05))),
                        new PercentRollingFilingMetricAdjuster(1.1),
                        new CapRollingFilingMetricAdjuster(2354.0),
                        new RoundingRollingFilingMetricAdjuster(0.25),
                        new NameRollingFilingMetricAdjuster(new HashMap<>(Map.of("west", 0.9, "online", 1.02, "south", 1.09))))),
                new ArrayList<>(),
                5.0,
                43068.6);
    }
}
