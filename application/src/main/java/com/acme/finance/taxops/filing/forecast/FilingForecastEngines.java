package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingForecastEngines {
    private FilingForecastEngines() {}

    public static FilingForecastEngine defaultFilingForecastEngine() {
        return new FilingForecastEngine(
                new ArrayList<>(List.of(
                        new CountryFilingForecastAdjuster(new HashMap<>(Map.of("central", 0.89, "west", 1.21, "east", 1.08))),
                        new FilingForecastFloorValueOffsetAdjuster(1.9),
                        new MinimumFilingForecastAdjuster(11.9))),
                new ArrayList<>(),
                0.9,
                2723.5);
    }
}
