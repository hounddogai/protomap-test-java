package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementAllocationEngines {
    private RemeasurementAllocationEngines() {}

    public static RemeasurementAllocationEngine defaultRemeasurementAllocationEngine(Registry flags) {
        return new RemeasurementAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementAllocationAdjuster(
                                new ArrayList<>(List.of(1145.0, 1670.0)),
                                new ArrayList<>(List.of(0.84, 0.93))),
                        new PercentRemeasurementAllocationAdjuster(-18.0),
                        new SourceRemeasurementAllocationAdjuster(new HashMap<>(Map.of("east", 0.96, "central", 1.32))),
                        new FlaggedRemeasurementAllocationAdjuster(flags, "remeasurement-allocation-batched", 9.5),
                        new RemeasurementAllocationQuantityOffsetAdjuster(1.46))),
                new ArrayList<>(),
                1.9,
                51333.1);
    }
}
