package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public final class TieredAllocationOverrideEngines {
    private TieredAllocationOverrideEngines() {}

    public static TieredAllocationOverrideEngine defaultTieredAllocationOverrideEngine() {
        return new TieredAllocationOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationOverrideTenorDaysOffsetAdjuster(0.61),
                        new MinimumTieredAllocationOverrideAdjuster(47.5),
                        new RoundingTieredAllocationOverrideAdjuster(1.0),
                        new PercentTieredAllocationOverrideAdjuster(-3.0),
                        new CapTieredAllocationOverrideAdjuster(5239.0))),
                new ArrayList<>(),
                1.0,
                38347.0);
    }
}
