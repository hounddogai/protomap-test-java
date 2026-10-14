package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateForecastEngines {
    private TemplateForecastEngines() {}

    public static TemplateForecastEngine defaultTemplateForecastEngine(Registry flags) {
        return new TemplateForecastEngine(
                new ArrayList<>(List.of(
                        new PercentTemplateForecastAdjuster(-24.0),
                        new TieredTemplateForecastAdjuster(
                                new ArrayList<>(List.of(2793.0, 5981.0)),
                                new ArrayList<>(List.of(0.99, 0.94))),
                        new FlaggedTemplateForecastAdjuster(flags, "template-forecast-pending", 2.0),
                        new TemplateForecastFloorValueOffsetAdjuster(0.4),
                        new SourceTemplateForecastAdjuster(new HashMap<>(Map.of("west", 0.82))),
                        new MinimumTemplateForecastAdjuster(46.7))),
                new ArrayList<>(),
                3.5,
                91445.3);
    }
}
