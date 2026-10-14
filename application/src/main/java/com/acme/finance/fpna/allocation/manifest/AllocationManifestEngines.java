package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationManifestEngines {
    private AllocationManifestEngines() {}

    public static AllocationManifestEngine defaultAllocationManifestEngine() {
        return new AllocationManifestEngine(
                new ArrayList<>(List.of(
                        new RoundingAllocationManifestAdjuster(0.5),
                        new NameAllocationManifestAdjuster(new HashMap<>(Map.of("north", 1.09, "central", 1.31))),
                        new TieredAllocationManifestAdjuster(
                                new ArrayList<>(List.of(126.0, 2653.0, 6982.0, 9176.0)),
                                new ArrayList<>(List.of(1.06, 0.92, 1.14, 1.0))))),
                new ArrayList<>(),
                2.8,
                11898.8);
    }
}
