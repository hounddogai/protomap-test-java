package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictFilingForecastEngines {
    private StrictFilingForecastEngines() {}

    public static StrictFilingForecastEngine defaultStrictFilingForecastEngine() {
        return new StrictFilingForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictFilingForecastAdjuster(1.0),
                        new PercentStrictFilingForecastAdjuster(-10.9),
                        new MinimumStrictFilingForecastAdjuster(7.1),
                        new CategoryStrictFilingForecastAdjuster(new HashMap<>(Map.of("west", 1.23, "central", 0.87))))),
                new ArrayList<>(),
                0.7,
                20346.8);
    }
}
