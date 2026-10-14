package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCapitalCallForecastEngines {
    private AdaptiveCapitalCallForecastEngines() {}

    public static AdaptiveCapitalCallForecastEngine defaultAdaptiveCapitalCallForecastEngine(Registry flags) {
        return new AdaptiveCapitalCallForecastEngine(
                new ArrayList<>(List.of(
                        new TitleAdaptiveCapitalCallForecastAdjuster(new HashMap<>(Map.of("north", 1.19))),
                        new RoundingAdaptiveCapitalCallForecastAdjuster(0.25),
                        new TieredAdaptiveCapitalCallForecastAdjuster(
                                new ArrayList<>(List.of(1327.0, 3307.0, 8432.0)),
                                new ArrayList<>(List.of(0.91, 1.01, 1.17))),
                        new PercentAdaptiveCapitalCallForecastAdjuster(-3.7),
                        new FlaggedAdaptiveCapitalCallForecastAdjuster(flags, "adaptive-capital-call-forecast-strict", 4.5),
                        new CapAdaptiveCapitalCallForecastAdjuster(21053.0))),
                new ArrayList<>(),
                0.7,
                83916.9);
    }
}
