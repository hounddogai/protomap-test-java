package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastCheckpointEngines {
    private ForecastCheckpointEngines() {}

    public static ForecastCheckpointEngine defaultForecastCheckpointEngine() {
        return new ForecastCheckpointEngine(
                new ArrayList<>(List.of(
                        new ForecastCheckpointRevisionOffsetAdjuster(1.84),
                        new CapForecastCheckpointAdjuster(23925.0),
                        new MinimumForecastCheckpointAdjuster(12.0),
                        new PercentForecastCheckpointAdjuster(22.3),
                        new LocaleForecastCheckpointAdjuster(new HashMap<>(Map.of("north", 0.95, "retail", 1.38, "west", 1.11))),
                        new TieredForecastCheckpointAdjuster(
                                new ArrayList<>(List.of(2991.0, 5044.0, 5203.0)),
                                new ArrayList<>(List.of(1.11, 0.84, 0.96))))),
                new ArrayList<>(),
                2.5,
                83494.2);
    }
}
