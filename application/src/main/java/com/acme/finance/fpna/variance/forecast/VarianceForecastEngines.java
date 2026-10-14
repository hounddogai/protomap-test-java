package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceForecastEngines {
    private VarianceForecastEngines() {}

    public static VarianceForecastEngine defaultVarianceForecastEngine(Registry flags) {
        return new VarianceForecastEngine(
                new ArrayList<>(List.of(
                        new MinimumVarianceForecastAdjuster(13.9),
                        new LabelVarianceForecastAdjuster(new HashMap<>(Map.of("south", 0.81))),
                        new FlaggedVarianceForecastAdjuster(flags, "variance-forecast-regional", 8.0),
                        new PercentVarianceForecastAdjuster(9.6))),
                new ArrayList<>(),
                1.5,
                89117.2);
    }
}
