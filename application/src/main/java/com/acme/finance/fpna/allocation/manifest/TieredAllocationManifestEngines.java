package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class TieredAllocationManifestEngines {
    private TieredAllocationManifestEngines() {}

    public static TieredAllocationManifestEngine defaultTieredAllocationManifestEngine() {
        return new TieredAllocationManifestEngine(
                new ArrayList<>(List.of(
                        new TieredTieredAllocationManifestAdjuster(
                                new ArrayList<>(List.of(7545.0, 9208.0)),
                                new ArrayList<>(List.of(0.99, 0.89))),
                        new PercentTieredAllocationManifestAdjuster(-8.8),
                        new TieredAllocationManifestCapacityOffsetAdjuster(0.89),
                        new CapTieredAllocationManifestAdjuster(35822.0))),
                new ArrayList<>(),
                3.2,
                51417.1);
    }
}
