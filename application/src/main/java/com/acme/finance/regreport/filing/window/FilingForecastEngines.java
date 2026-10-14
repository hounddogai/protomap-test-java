package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingForecastEngines {
    private FilingForecastEngines() {}

    public static FilingForecastEngine defaultFilingForecastEngine() {
        return new FilingForecastEngine(
                new ArrayList<>(List.of(
                        new CapFilingForecastAdjuster(40324.0),
                        new PercentFilingForecastAdjuster(19.8),
                        new TitleFilingForecastAdjuster(new HashMap<>(Map.of("west", 0.76, "online", 1.1))),
                        new MinimumFilingForecastAdjuster(37.9),
                        new TieredFilingForecastAdjuster(
                                new ArrayList<>(List.of(1702.0, 2727.0)),
                                new ArrayList<>(List.of(0.86, 0.99))))),
                new ArrayList<>(),
                3.5,
                35269.2);
    }
}
