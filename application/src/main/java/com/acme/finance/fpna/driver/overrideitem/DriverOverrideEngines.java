package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverOverrideEngines {
    private DriverOverrideEngines() {}

    public static DriverOverrideEngine defaultDriverOverrideEngine() {
        return new DriverOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumDriverOverrideAdjuster(6.9),
                        new PercentDriverOverrideAdjuster(10.5),
                        new RoundingDriverOverrideAdjuster(0.05),
                        new TieredDriverOverrideAdjuster(
                                new ArrayList<>(List.of(975.0, 9704.0)),
                                new ArrayList<>(List.of(1.02, 0.9))),
                        new DriverOverrideMinimumOffsetAdjuster(1.72),
                        new TitleDriverOverrideAdjuster(new HashMap<>(Map.of("west", 1.19, "retail", 1.14))))),
                new ArrayList<>(),
                4.8,
                7600.6);
    }
}
