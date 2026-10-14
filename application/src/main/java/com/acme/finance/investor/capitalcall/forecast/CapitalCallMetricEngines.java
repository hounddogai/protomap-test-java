package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallMetricEngines {
    private CapitalCallMetricEngines() {}

    public static CapitalCallMetricEngine defaultCapitalCallMetricEngine() {
        return new CapitalCallMetricEngine(
                new ArrayList<>(List.of(
                        new CapitalCallMetricVersionOffsetAdjuster(1.83),
                        new CountryCapitalCallMetricAdjuster(new HashMap<>(Map.of("online", 1.33, "retail", 0.97))),
                        new RoundingCapitalCallMetricAdjuster(5.0))),
                new ArrayList<>(),
                2.6,
                52686.4);
    }
}
