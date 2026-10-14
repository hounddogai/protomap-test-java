package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalForecastEngines {
    private RenewalForecastEngines() {}

    public static RenewalForecastEngine defaultRenewalForecastEngine() {
        return new RenewalForecastEngine(
                new ArrayList<>(List.of(
                        new CapRenewalForecastAdjuster(29893.0),
                        new LabelRenewalForecastAdjuster(new HashMap<>(Map.of("south", 1.07, "retail", 0.85))),
                        new MinimumRenewalForecastAdjuster(45.3),
                        new RenewalForecastRatioOffsetAdjuster(0.2))),
                new ArrayList<>(),
                3.1,
                21294.1);
    }
}
