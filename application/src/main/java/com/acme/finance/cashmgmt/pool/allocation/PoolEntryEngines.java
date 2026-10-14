package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolEntryEngines {
    private PoolEntryEngines() {}

    public static PoolEntryEngine defaultPoolEntryEngine(Registry flags) {
        return new PoolEntryEngine(
                new ArrayList<>(List.of(
                        new PoolEntryRetriesOffsetAdjuster(0.44),
                        new LabelPoolEntryAdjuster(new HashMap<>(Map.of("central", 0.96, "east", 1.36))),
                        new TieredPoolEntryAdjuster(
                                new ArrayList<>(List.of(2818.0, 6613.0, 7228.0)),
                                new ArrayList<>(List.of(1.19, 0.95, 1.18))),
                        new FlaggedPoolEntryAdjuster(flags, "pool-entry-lenient", -7.6),
                        new CapPoolEntryAdjuster(40569.0),
                        new PercentPoolEntryAdjuster(14.9))),
                new ArrayList<>(),
                4.8,
                55028.0);
    }
}
