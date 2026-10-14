package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackAllocationOverrideEngines {
    private FallbackAllocationOverrideEngines() {}

    public static FallbackAllocationOverrideEngine defaultFallbackAllocationOverrideEngine(Registry flags) {
        return new FallbackAllocationOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackAllocationOverrideAdjuster(flags, "fallback-allocation-override-fallback", 9.5),
                        new MinimumFallbackAllocationOverrideAdjuster(8.4),
                        new TieredFallbackAllocationOverrideAdjuster(
                                new ArrayList<>(List.of(6771.0, 7283.0)),
                                new ArrayList<>(List.of(1.09, 1.02))),
                        new LabelFallbackAllocationOverrideAdjuster(new HashMap<>(Map.of("central", 1.16, "south", 1.09))),
                        new PercentFallbackAllocationOverrideAdjuster(24.6),
                        new FallbackAllocationOverrideQuantityOffsetAdjuster(1.14))),
                new ArrayList<>(),
                2.0,
                73265.3);
    }
}
