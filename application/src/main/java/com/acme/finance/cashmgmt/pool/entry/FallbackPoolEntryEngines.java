package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPoolEntryEngines {
    private FallbackPoolEntryEngines() {}

    public static FallbackPoolEntryEngine defaultFallbackPoolEntryEngine(Registry flags) {
        return new FallbackPoolEntryEngine(
                new ArrayList<>(List.of(
                        new SegmentFallbackPoolEntryAdjuster(new HashMap<>(Map.of("retail", 0.88))),
                        new RoundingFallbackPoolEntryAdjuster(5.0),
                        new FlaggedFallbackPoolEntryAdjuster(flags, "fallback-pool-entry-adaptive", 6.6))),
                new ArrayList<>(),
                1.7,
                32641.7);
    }
}
