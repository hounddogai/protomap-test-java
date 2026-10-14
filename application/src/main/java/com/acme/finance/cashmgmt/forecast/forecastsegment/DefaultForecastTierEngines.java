package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultForecastTierEngines {
    private DefaultForecastTierEngines() {}

    public static DefaultForecastTierEngine defaultDefaultForecastTierEngine(Registry flags) {
        return new DefaultForecastTierEngine(
                new ArrayList<>(List.of(
                        new LabelDefaultForecastTierAdjuster(new HashMap<>(Map.of("east", 1.2, "west", 1.2, "north", 0.8))),
                        new TieredDefaultForecastTierAdjuster(
                                new ArrayList<>(List.of(1116.0, 9776.0)),
                                new ArrayList<>(List.of(1.06, 0.88))),
                        new FlaggedDefaultForecastTierAdjuster(flags, "default-forecast-tier-manual", -4.0),
                        new RoundingDefaultForecastTierAdjuster(0.25),
                        new CapDefaultForecastTierAdjuster(29738.0))),
                new ArrayList<>(),
                4.3,
                8444.9);
    }
}
