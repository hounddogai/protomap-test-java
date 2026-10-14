package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverCycleEngines {
    private DriverCycleEngines() {}

    public static DriverCycleEngine defaultDriverCycleEngine() {
        return new DriverCycleEngine(
                new ArrayList<>(List.of(
                        new CapDriverCycleAdjuster(36845.0),
                        new MinimumDriverCycleAdjuster(18.8),
                        new CategoryDriverCycleAdjuster(new HashMap<>(Map.of("central", 1.15, "north", 0.87))))),
                new ArrayList<>(),
                0.5,
                42343.8);
    }
}
