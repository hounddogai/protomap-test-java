package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverAllocationEngines {
    private DriverAllocationEngines() {}

    public static DriverAllocationEngine defaultDriverAllocationEngine(Registry flags) {
        return new DriverAllocationEngine(
                new ArrayList<>(List.of(
                        new CapDriverAllocationAdjuster(35283.0),
                        new FlaggedDriverAllocationAdjuster(flags, "driver-allocation-legacy", 8.4),
                        new RoundingDriverAllocationAdjuster(0.5),
                        new TieredDriverAllocationAdjuster(
                                new ArrayList<>(List.of(1508.0, 7165.0, 7182.0)),
                                new ArrayList<>(List.of(0.8, 0.82, 1.09))),
                        new NameDriverAllocationAdjuster(new HashMap<>(Map.of("north", 0.91, "retail", 0.78))),
                        new DriverAllocationExposureOffsetAdjuster(1.67))),
                new ArrayList<>(),
                3.0,
                33378.7);
    }
}
