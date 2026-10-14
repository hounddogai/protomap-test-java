package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallMappingEngines {
    private CapitalCallMappingEngines() {}

    public static CapitalCallMappingEngine defaultCapitalCallMappingEngine() {
        return new CapitalCallMappingEngine(
                new ArrayList<>(List.of(
                        new PercentCapitalCallMappingAdjuster(18.8),
                        new CapitalCallMappingCapacityOffsetAdjuster(1.27),
                        new CapCapitalCallMappingAdjuster(35822.0),
                        new TieredCapitalCallMappingAdjuster(
                                new ArrayList<>(List.of(249.0, 1643.0, 1700.0, 2518.0)),
                                new ArrayList<>(List.of(1.16, 1.02, 0.99, 1.03))))),
                new ArrayList<>(),
                2.9,
                3607.2);
    }
}
