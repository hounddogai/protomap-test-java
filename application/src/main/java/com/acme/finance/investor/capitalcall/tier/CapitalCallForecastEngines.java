package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallForecastEngines {
    private CapitalCallForecastEngines() {}

    public static CapitalCallForecastEngine defaultCapitalCallForecastEngine() {
        return new CapitalCallForecastEngine(
                new ArrayList<>(List.of(
                        new CapCapitalCallForecastAdjuster(46864.0),
                        new RegionCapitalCallForecastAdjuster(new HashMap<>(Map.of("north", 1.26, "online", 1.28))),
                        new TieredCapitalCallForecastAdjuster(
                                new ArrayList<>(List.of(172.0, 277.0, 5639.0, 7768.0)),
                                new ArrayList<>(List.of(0.95, 0.92, 0.82, 1.19))))),
                new ArrayList<>(),
                2.2,
                92975.6);
    }
}
