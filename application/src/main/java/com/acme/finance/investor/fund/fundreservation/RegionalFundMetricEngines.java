package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalFundMetricEngines {
    private RegionalFundMetricEngines() {}

    public static RegionalFundMetricEngine defaultRegionalFundMetricEngine() {
        return new RegionalFundMetricEngine(
                new ArrayList<>(List.of(
                        new CapRegionalFundMetricAdjuster(5461.0),
                        new RoundingRegionalFundMetricAdjuster(0.25),
                        new PercentRegionalFundMetricAdjuster(19.1),
                        new MinimumRegionalFundMetricAdjuster(26.7),
                        new NameRegionalFundMetricAdjuster(new HashMap<>(Map.of("west", 0.72, "central", 0.86, "north", 0.75))))),
                new ArrayList<>(),
                4.2,
                57906.3);
    }
}
