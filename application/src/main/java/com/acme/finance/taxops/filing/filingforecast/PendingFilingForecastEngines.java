package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingFilingForecastEngines {
    private PendingFilingForecastEngines() {}

    public static PendingFilingForecastEngine defaultPendingFilingForecastEngine() {
        return new PendingFilingForecastEngine(
                new ArrayList<>(List.of(
                        new CapPendingFilingForecastAdjuster(9631.0),
                        new PercentPendingFilingForecastAdjuster(2.5),
                        new MinimumPendingFilingForecastAdjuster(25.9),
                        new TieredPendingFilingForecastAdjuster(
                                new ArrayList<>(List.of(1442.0, 4247.0, 8897.0, 9173.0)),
                                new ArrayList<>(List.of(0.82, 1.04, 0.89, 0.82))),
                        new RegionPendingFilingForecastAdjuster(new HashMap<>(Map.of("retail", 0.89, "online", 1.06))))),
                new ArrayList<>(),
                1.0,
                14492.1);
    }
}
