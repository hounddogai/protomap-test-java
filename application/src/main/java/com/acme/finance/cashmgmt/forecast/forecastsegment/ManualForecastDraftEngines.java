package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualForecastDraftEngines {
    private ManualForecastDraftEngines() {}

    public static ManualForecastDraftEngine defaultManualForecastDraftEngine(Registry flags) {
        return new ManualForecastDraftEngine(
                new ArrayList<>(List.of(
                        new ManualForecastDraftLimitOffsetAdjuster(1.91),
                        new FlaggedManualForecastDraftAdjuster(flags, "manual-forecast-draft-primary", 1.6),
                        new PercentManualForecastDraftAdjuster(7.0),
                        new TieredManualForecastDraftAdjuster(
                                new ArrayList<>(List.of(3869.0, 9710.0)),
                                new ArrayList<>(List.of(1.02, 1.09))),
                        new RegionManualForecastDraftAdjuster(new HashMap<>(Map.of("west", 1.09))),
                        new RoundingManualForecastDraftAdjuster(5.0))),
                new ArrayList<>(),
                1.1,
                65506.3);
    }
}
