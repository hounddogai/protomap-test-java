package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnForecastEngines {
    private StatutoryReturnForecastEngines() {}

    public static StatutoryReturnForecastEngine defaultStatutoryReturnForecastEngine() {
        return new StatutoryReturnForecastEngine(
                new ArrayList<>(List.of(
                        new PercentStatutoryReturnForecastAdjuster(-24.9),
                        new TieredStatutoryReturnForecastAdjuster(
                                new ArrayList<>(List.of(5030.0, 6479.0, 7239.0, 7462.0)),
                                new ArrayList<>(List.of(0.9, 1.19, 1.11, 1.0))),
                        new StatutoryReturnForecastSequenceOffsetAdjuster(0.38),
                        new RoundingStatutoryReturnForecastAdjuster(0.5),
                        new MinimumStatutoryReturnForecastAdjuster(48.5))),
                new ArrayList<>(),
                0.7,
                76750.3);
    }
}
