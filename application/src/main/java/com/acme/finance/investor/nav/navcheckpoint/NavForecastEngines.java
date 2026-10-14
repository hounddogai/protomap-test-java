package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavForecastEngines {
    private NavForecastEngines() {}

    public static NavForecastEngine defaultNavForecastEngine() {
        return new NavForecastEngine(
                new ArrayList<>(List.of(
                        new PercentNavForecastAdjuster(-21.9),
                        new MinimumNavForecastAdjuster(15.9),
                        new CapNavForecastAdjuster(27590.0),
                        new RoundingNavForecastAdjuster(0.1),
                        new LabelNavForecastAdjuster(new HashMap<>(Map.of("west", 1.21, "central", 1.13))))),
                new ArrayList<>(),
                4.9,
                63967.5);
    }
}
