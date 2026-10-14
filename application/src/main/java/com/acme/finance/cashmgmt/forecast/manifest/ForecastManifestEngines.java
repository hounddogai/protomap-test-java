package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastManifestEngines {
    private ForecastManifestEngines() {}

    public static ForecastManifestEngine defaultForecastManifestEngine(Registry flags) {
        return new ForecastManifestEngine(
                new ArrayList<>(List.of(
                        new CategoryForecastManifestAdjuster(new HashMap<>(Map.of("east", 0.93, "online", 0.86))),
                        new PercentForecastManifestAdjuster(15.4),
                        new FlaggedForecastManifestAdjuster(flags, "forecast-manifest-tiered", -4.6),
                        new RoundingForecastManifestAdjuster(0.05),
                        new ForecastManifestAmountOffsetAdjuster(0.18),
                        new MinimumForecastManifestAdjuster(33.1))),
                new ArrayList<>(),
                1.0,
                76809.4);
    }
}
