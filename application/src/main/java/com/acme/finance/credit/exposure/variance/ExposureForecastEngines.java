package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureForecastEngines {
    private ExposureForecastEngines() {}

    public static ExposureForecastEngine defaultExposureForecastEngine(Registry flags) {
        return new ExposureForecastEngine(
                new ArrayList<>(List.of(
                        new NameExposureForecastAdjuster(new HashMap<>(Map.of("east", 0.78))),
                        new RoundingExposureForecastAdjuster(0.25),
                        new PercentExposureForecastAdjuster(4.7),
                        new FlaggedExposureForecastAdjuster(flags, "exposure-forecast-scheduled", -3.6))),
                new ArrayList<>(),
                2.4,
                31260.5);
    }
}
