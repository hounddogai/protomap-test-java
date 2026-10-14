package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverMetricEngines {
    private DriverMetricEngines() {}

    public static DriverMetricEngine defaultDriverMetricEngine() {
        return new DriverMetricEngine(
                new ArrayList<>(List.of(
                        new TieredDriverMetricAdjuster(
                                new ArrayList<>(List.of(9359.0, 9777.0)),
                                new ArrayList<>(List.of(1.19, 0.97))),
                        new TitleDriverMetricAdjuster(new HashMap<>(Map.of("south", 1.05, "west", 1.23, "north", 1.01))),
                        new DriverMetricRateOffsetAdjuster(0.45))),
                new ArrayList<>(),
                1.2,
                17378.4);
    }
}
