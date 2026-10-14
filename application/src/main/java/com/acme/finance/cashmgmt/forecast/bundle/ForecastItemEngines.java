package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastItemEngines {
    private ForecastItemEngines() {}

    public static ForecastItemEngine defaultForecastItemEngine(Registry flags) {
        return new ForecastItemEngine(
                new ArrayList<>(List.of(
                        new PercentForecastItemAdjuster(23.9),
                        new RoundingForecastItemAdjuster(5.0),
                        new FlaggedForecastItemAdjuster(flags, "forecast-item-capped", 1.9),
                        new TieredForecastItemAdjuster(
                                new ArrayList<>(List.of(2371.0, 5074.0, 8363.0)),
                                new ArrayList<>(List.of(1.08, 1.1, 1.0))),
                        new LabelForecastItemAdjuster(new HashMap<>(Map.of("south", 0.71, "central", 0.76))))),
                new ArrayList<>(),
                3.7,
                21113.1);
    }
}
