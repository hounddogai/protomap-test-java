package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NexusVarianceEngines {
    private NexusVarianceEngines() {}

    public static NexusVarianceEngine defaultNexusVarianceEngine(Registry flags) {
        return new NexusVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedNexusVarianceAdjuster(flags, "nexus-variance-rolling", 7.7),
                        new CapNexusVarianceAdjuster(7122.0),
                        new MinimumNexusVarianceAdjuster(4.4),
                        new PercentNexusVarianceAdjuster(15.0),
                        new RoundingNexusVarianceAdjuster(0.25))),
                new ArrayList<>(),
                3.2,
                55872.1);
    }
}
