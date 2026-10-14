package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseForecastEngines {
    private PeriodCloseForecastEngines() {}

    public static PeriodCloseForecastEngine defaultPeriodCloseForecastEngine() {
        return new PeriodCloseForecastEngine(
                new ArrayList<>(List.of(
                        new CapPeriodCloseForecastAdjuster(43710.0),
                        new CountryPeriodCloseForecastAdjuster(
                                new HashMap<>(Map.of("south", 1.17, "east", 1.25, "online", 1.31))),
                        new PeriodCloseForecastSequenceOffsetAdjuster(1.58))),
                new ArrayList<>(),
                1.4,
                31498.9);
    }
}
