package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NexusCycleEngines {
    private NexusCycleEngines() {}

    public static NexusCycleEngine defaultNexusCycleEngine(Registry flags) {
        return new NexusCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingNexusCycleAdjuster(0.1),
                        new FlaggedNexusCycleAdjuster(flags, "nexus-cycle-pending", 2.5),
                        new MinimumNexusCycleAdjuster(14.0),
                        new NexusCycleBatchSizeOffsetAdjuster(1.54))),
                new ArrayList<>(),
                4.7,
                68346.1);
    }
}
