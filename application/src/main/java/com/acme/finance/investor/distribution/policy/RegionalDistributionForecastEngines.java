package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalDistributionForecastEngines {
    private RegionalDistributionForecastEngines() {}

    public static RegionalDistributionForecastEngine defaultRegionalDistributionForecastEngine() {
        return new RegionalDistributionForecastEngine(
                new ArrayList<>(List.of(
                        new SourceRegionalDistributionForecastAdjuster(new HashMap<>(Map.of("central", 1.23))),
                        new RegionalDistributionForecastRatioOffsetAdjuster(0.37),
                        new CapRegionalDistributionForecastAdjuster(17854.0),
                        new RoundingRegionalDistributionForecastAdjuster(0.05))),
                new ArrayList<>(),
                0.6,
                40732.7);
    }
}
